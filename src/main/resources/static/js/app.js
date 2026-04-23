let currentPage = 'dashboard';
let historyStack = [];
let currentFilter = null;
let currentFilterSetInternally = false;

document.addEventListener('DOMContentLoaded', () => {
    showPage('dashboard');
});

// Navigation
function showPage(page, saveHistory = true, filter = null) {
    if (saveHistory && (currentPage !== page || (filter !== currentFilter))) {
        historyStack.push({ page: currentPage, filter: currentFilter });
    }
    currentPage = page;
    if (filter !== null) {
        currentFilter = filter;
        currentFilterSetInternally = true;
    }
    
    // Gérer les liens actifs
    document.querySelectorAll('nav a').forEach(a => a.classList.remove('active'));
    document.querySelectorAll('nav a').forEach(a => {
        if (a.getAttribute('onclick') && a.getAttribute('onclick').includes(`showPage('${page}')`)) {
            a.classList.add('active');
        }
    });

    // Reset filter if navigating normally via sidebar
    if (saveHistory && !currentFilterSetInternally) {
        currentFilter = null;
    }
    currentFilterSetInternally = false;

    const content = document.getElementById('content');
    const title = document.getElementById('page-title');

    // Bouton retour (Va et Vient manuel)
    let backBtn = '';
    if (historyStack.length > 0) {
        backBtn = `<button class="btn-back" onclick="goBack()" style="margin-bottom: 1rem;"><img src="https://img.icons8.com/material-outlined/24/000000/left.png" style="width: 16px;"/> Retour</button>`;
    }

    switch(page) {
        case 'dashboard':
            title.innerText = "ETU003588";
            content.innerHTML = `
                <div class="header"><h3>Bienvenue sur Forage Admin</h3></div>
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1rem;">
                    <div class="card" style="background: #eff6ff; cursor: pointer;" onclick="showPage('clients')"><h4>Total Clients</h4><h2 id="total-clients">...</h2></div>
                    <div class="card" style="background: #f1f5f9; cursor: pointer;" onclick="showPage('demandes')"><h4>Total Demandes</h4><h2 id="total-demandes">...</h2></div>
                     <div class="card" style="background: #eff6ff"><h4>Statistiques par status</h4><div id="affichage-stat">...</div></div>
                    <div class="card" style="background: #f1f5f9; cursor: pointer;" onclick="showPage('devis')"><h4>Nombre Devis</h4><h2 id="total-devis">...</h2></div>
                    <div class="card" style="background: #f1f5f9; cursor: pointer;" onclick="showPage('devis')">
                        <h4>Chiffre d'Affaire Prévisionnel</h4>
                        <h2 id="affichage-ca">00.00 MGA</h2>
                    </div>
                </div>
            `;
            loadStats();
            chargerChiffreAffaireDahsboard();
            break;
        case 'clients':
            title.innerText = "Gestion des Clients";
            content.innerHTML = `
                ${backBtn}
                <div class="header"><h3>Liste des Clients</h3><button class="btn btn-primary" onclick="showAddClientModal()">+ Ajouter</button></div>
                <table><thead><tr><th>ID</th><th>Nom</th><th>Contact</th></tr></thead><tbody id="tbody-clients"></tbody></table>
            `;
            loadClients();
            break;
        case 'demandes':
            let filterTitle = "Suivi des Demandes";
            let filterHeader = "Liste des Demandes";
            if (currentFilter) {
                if (currentFilter.type === 'client') {
                    filterTitle = `Demandes - ${currentFilter.name}`;
                    filterHeader = `Demandes de ${currentFilter.name}`;
                } else if (currentFilter.type === 'status') {
                    filterTitle = `Demandes - ${currentFilter.name}`;
                    filterHeader = `Demandes avec le statut "${currentFilter.name}"`;
                }
            }
            title.innerText = filterTitle;
            content.innerHTML = `
                ${backBtn}
                <div class="header">
                    <h3>${filterHeader}</h3>
                    <button class="btn btn-primary" onclick="showAddDemandeModal()">+ Ajouter</button>
                </div>
                <table><thead><tr><th>ID</th><th>Client</th><th>District</th><th>Lieu</th><th>Date</th><th>Statut</th><th>Actions</th></tr></thead><tbody id="tbody-demandes"></tbody></table>
            `;
            loadDemandes(currentFilter);
            break;
        case 'type-devis':
            title.innerText = "Types de Devis";
            content.innerHTML = `
                ${backBtn}
                <div class="header"><h3>Types de Devis</h3><button class="btn btn-primary" onclick="showAddTypeDevisModal()">+ Ajouter</button></div>
                <table><thead><tr><th>ID</th><th>Libelle</th></tr></thead><tbody id="tbody-type-devis"></tbody></table>
            `;
            loadTypeDevis();
            break;
        case 'devis':
            let devisTitle = "Gestion des Devis";
            let devisHeader = "Liste des Devis";
            if (currentFilter) {
                if (currentFilter.type === 'demande') {
                    devisTitle = `Devis - Demande #${currentFilter.id}`;
                    devisHeader = `Devis pour la Demande #${currentFilter.id}`;
                } else if (currentFilter.type === 'type-devis') {
                    devisTitle = `Devis - ${currentFilter.name}`;
                    devisHeader = `Devis de type "${currentFilter.name}"`;
                }
            }
            title.innerText = devisTitle;
            content.innerHTML = `
                ${backBtn}
                <div class="header"><h3>${devisHeader}</h3><button class="btn btn-primary" onclick="showAddDevisModal()">+ Nouveau Devis</button></div>
                <table><thead><tr><th>ID</th><th>Type</th><th>Demande</th><th>Date</th><th>Montant</th><th>Actions</th></tr></thead><tbody id="tbody-devis"></tbody></table>
            `;
            loadDevis(currentFilter);
            break;
        case 'devis-form':
            title.innerText = "Nouveau Devis";
            content.innerHTML = `
                ${backBtn}
                <div class="card">
                    <div class="header"><h3>Détails de la demande</h3></div>
                    <div class="form-grid">
                        <div class="form-group">
                            <label>ID Demande</label>
                            <input type="number" id="id-demande" class="form-control" onblur="checkDemande()" placeholder="Entrez l'ID de la demande">
                        </div>
                        <div class="form-group">
                            <label>Client</label>
                            <input type="text" id="client-name" class="form-control" readonly placeholder="-">
                        </div>
                        <div class="form-group">
                            <label>District</label>
                            <input type="text" id="district" class="form-control" readonly placeholder="-">
                        </div>
                        <div class="form-group">
                            <label>Lieu</label>
                            <input type="text" id="lieu" class="form-control" readonly placeholder="-">
                        </div>
                    </div>
                </div>

                <div class="card" style="margin-top: 20px;">
                    <div class="header"><h3>Détails du Devis</h3></div>
                    <div class="form-grid" style="margin-bottom: 20px;">
                        <div class="form-group" style="max-width: 300px;">
                            <label>Type de Devis</label>
                            <select id="type-devis-select" class="form-control">
                                <option value="">Sélectionnez un type</option>
                            </select>
                        </div>
                    </div>

                    <table id="details-table" style="width: 100%; text-align: left; border-collapse: collapse;">
                        <thead>
                            <tr style="border-bottom: 1px solid #e2e8f0;">
                                <th style="padding: 10px;">Libellé prestation</th>
                                <th style="padding: 10px; width: 15%;">PU</th>
                                <th style="padding: 10px; width: 15%;">Quantité</th>
                                <th style="padding: 10px; width: 15%;">Total Ligne</th>
                                <th style="padding: 10px; width: 5%;">Action</th>
                            </tr>
                        </thead>
                        <tbody id="details-body">
                            <!-- Les lignes s'ajouteront ici -->
                        </tbody>
                    </table>

                    <div style="margin-top: 15px; display: flex; justify-content: space-between; align-items: center;">
                        <button class="btn btn-primary" onclick="addRow()" style="background-color: #10b981; border: none;">+ Ajouter prestation</button>
                        <h3 style="margin: 0; color: #0f172a;">Montant Total: <span id="montant-total">0.00</span> Ar</h3>
                    </div>

                    <div style="margin-top: 30px; text-align: right;">
                        <button class="btn btn-primary" onclick="submitDevis()" style="padding: 10px 20px; font-size: 1.1em;">Enregistrer le Devis</button>
                    </div>
                </div>
            `;
            loadTypeDevisOptions();
            setTimeout(() => addRow(), 100);
            break;
        case 'status-history':
            let statusTitle = "Historique des Statuts";
            let statusHeader = "Liste des Statuts";
            if (currentFilter && currentFilter.type === 'demande') {
                statusTitle = `Statuts - Demande #${currentFilter.id}`;
                statusHeader = `Historique des Statuts pour la Demande #${currentFilter.id}`;
            }
            title.innerText = statusTitle;
            content.innerHTML = `
                ${backBtn}
                <div class="header">
                    <h3>${statusHeader}</h3>
                    <div style="display: flex; gap: 10px; align-items: center;">
                        <input type="number" id="filter-demande" class="form-control" placeholder="ID Demande" style="width: 150px;" value="${(currentFilter && currentFilter.type === 'demande') ? currentFilter.id : ''}">
                        <button class="btn btn-primary" onclick="viewStatusByDemande(document.getElementById('filter-demande').value)">Filtrer</button>
                        <button class="btn" onclick="showPage('status-history')">Réinitialiser</button>
                    </div>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Demande</th>
                            <th>Client</th>
                            <th>District</th>
                            <th>Lieu</th>
                            <th>Statut</th>
                            <th>Observation</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody id="tbody-status"></tbody>
                </table>
            `;
            loadStatusHistory(currentFilter);
            break;
        case 'status-form':
            title.innerText = "Nouveau Statut";
            content.innerHTML = `
                ${backBtn}
                <div class="card" style="max-width: 500px; margin: 0 auto;">
                    <form onsubmit="submitStatus(event)">
                        <div class="form-group">
                            <label>ID Demande</label>
                            <input type="number" id="s-demande" required class="form-control" placeholder="Entrez l'ID de la demande">
                        </div>
                        <div class="form-group" style="margin-top: 15px;">
                            <label>Statut</label>
                            <select id="s-status" required class="form-control"></select>
                        </div>
                        <div class="form-group" style="margin-top: 15px;">
                            <label>Observation</label>
                            <textarea id="s-obs" required class="form-control" rows="3" placeholder="Description de l'état..."></textarea>
                        </div>
                        <div class="form-group" style="margin-top: 15px;">
                            <label>Date et heure</label>
                            <input type="datetime-local" id="s-date" class="form-control">
                        </div>
                        <div style="margin-top: 20px; text-align: right;">
                            <button type="submit" class="btn btn-primary">Enregistrer le statut</button>
                        </div>
                    </form>
                </div>
            `;
            loadStatusOptions();
            // Pré-remplir la date d'aujourd'hui
            document.getElementById('s-date').valueAsDate = new Date();
            break;
    }
}

function updateNavStatus() {
    document.querySelectorAll('nav a').forEach(a => {
        a.classList.remove('active');
        const text = a.innerText.toLowerCase();
        if (text.includes(currentPage) || (currentPage === 'type-devis' && text.includes('types'))) a.classList.add('active');
    });
}

// API Loaders
async function loadClients() {
    const data = await fetch('/api/clients').then(res => res.json());
    document.getElementById('tbody-clients').innerHTML = data.map(c => `
        <tr onclick="viewDemandesByClient(${c.id}, '${c.nom}')" style="cursor: pointer;" title="Voir les demandes de ce client">
            <td>${c.id}</td>
            <td>${c.nom}</td>
            <td>${c.contact}</td>
        </tr>
    `).join('');
}

async function loadDemandes(filter = null) {
    let url = '/api/demandes';
    if (filter) {
        if (filter.type === 'client') {
            url = `/api/demandes/client/${filter.id}`;
        } else if (filter.type === 'status') {
            url = `/api/demandes/status/${filter.id}`;
        }
    }
    const data = await fetch(url).then(res => res.json());
    document.getElementById('tbody-demandes').innerHTML = data.map(d => `
        <tr>
            <td>${d.id}</td>
            <td onclick="viewDemandesByClient(${d.idClient}, '${d.clientName}')" style="cursor: pointer; color: #3b82f6;" title="Voir ce client">${d.clientName || 'Inconnu'}</td>
            <td>${d.district}</td>
            <td>${d.lieu}</td>
            <td>${new Date(d.daty).toLocaleDateString()}</td>
            <td><span class="badge" onclick="viewDemandesByStatusFromName('${d.status}')" style="cursor: pointer;">${d.status || 'N/A'}</span></td>
            <td>
                <div style="display: flex; gap: 5px;">
                    <button class="btn btn-sm" onclick="viewDemandeLifeCycle(${d.id})" title="Aperçu rapide">Cycle</button>
                    <button class="btn btn-sm btn-outline-primary" onclick="viewStatusByDemande(${d.id})" title="Historique complet">Statuts</button>
                    <button class="btn btn-sm btn-outline-primary" onclick="viewDevisByDemande(${d.id})" title="Voir les devis">Devis</button>
                </div>
            </td>
        </tr>
    `).join('');
}

function viewDemandesByClient(idClient, clientName) {
    showPage('demandes', true, { type: 'client', id: idClient, name: clientName });
}

async function viewDemandesByStatus(idStatus, libelle) {
    showPage('demandes', true, { type: 'status', id: idStatus, name: libelle });
}

async function viewDemandesByStatusFromName(statusName) {
    const statuses = await fetch('/api/status').then(res => res.json());
    const status = statuses.find(s => s.libelle === statusName);
    if (status) {
        viewDemandesByStatus(status.id, status.libelle);
    }
}

function viewDevisByDemande(idDemande) {
    showPage('devis', true, { type: 'demande', id: idDemande });
}

async function viewDevisByType(idType, typeName) {
    showPage('devis', true, { type: 'type-devis', id: idType, name: typeName });
}

function viewStatusByDemande(idDemande) {
    if (!idDemande) {
        showPage('status-history');
        return;
    }
    showPage('status-history', true, { type: 'demande', id: idDemande });
}

async function loadTypeDevis() {
    const data = await fetch('/api/type-devis').then(res => res.json());
    document.getElementById('tbody-type-devis').innerHTML = data.map(t => `
        <tr onclick="viewDevisByType(${t.id}, '${t.libelle}')" style="cursor: pointer;" title="Voir les devis de ce type">
            <td>${t.id}</td>
            <td>${t.libelle}</td>
        </tr>
    `).join('');
}

async function loadDevis(filter = null) {
    let url = '/api/devis';
    if (filter) {
        if (filter.type === 'demande') {
            url = `/api/devis/demande/${filter.id}`;
        } else if (filter.type === 'type-devis') {
            url = `/api/devis/type/${filter.id}`;
        }
    }
    const data = await fetch(url).then(res => res.json());
    document.getElementById('tbody-devis').innerHTML = data.map(d => `
        <tr>
            <td>${d.id}</td>
            <td onclick="viewDevisByType(${d.idTypeDevis}, 'Type #${d.idTypeDevis}')" style="cursor: pointer; color: #3b82f6;">#${d.idTypeDevis}</td>
            <td onclick="viewStatusByDemande(${d.idDemande})" style="cursor: pointer; color: #3b82f6;">#${d.idDemande}</td>
            <td>${new Date(d.daty).toLocaleDateString()}</td>
            <td>${d.montantTotal} Ar</td>
            <td><button class="btn" onclick="viewDetails(${d.id})">Détails</button></td>
        </tr>
    `).join('');
}

// Modals
function openModal(title, html) {
    document.getElementById('modal-title').innerText = title;
    document.getElementById('modal-content').innerHTML = html;
    document.getElementById('modal').style.display = 'flex';
}
function closeModal() { document.getElementById('modal').style.display = 'none'; }

function showAddClientModal() {
    openModal("Ajouter un Client", `
        <form onsubmit="saveClient(event)">
            <label>Nom</label><input type="text" id="c-nom" required class="card" style="width:100%; margin-bottom:1rem;">
            <label>Contact</label><input type="text" id="c-contact" required class="card" style="width:100%; margin-bottom:1rem;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
        </form>
    `);
}

async function saveClient(e) {
    e.preventDefault();
    const body = { nom: document.getElementById('c-nom').value, contact: document.getElementById('c-contact').value };
    await fetch('/api/clients', { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(body) });
    closeModal(); loadClients();
}

async function showAddDemandeModal() {
    const clients = await fetch('/api/clients').then(res => res.json());
    openModal("Nouvelle Demande", `
        <form onsubmit="saveDemande(event)">
            <label>Client</label>
            <select id="d-client" class="card" style="width:100%; margin-bottom:1rem;">
                ${clients.map(c => `<option value="${c.id}">${c.nom}</option>`).join('')}
            </select>
            <label>District</label><input type="text" id="d-dist" required class="card" style="width:100%; margin-bottom:1rem;">
            <label>Lieu</label><input type="text" id="d-lieu" required class="card" style="width:100%; margin-bottom:1rem;">
            <label>Date</label><input type="date" id="d-date" required class="card" style="width:100%; margin-bottom:1rem;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
        </form>
    `);
}

async function saveDemande(e) {
    e.preventDefault();
    const dateVal = document.getElementById('d-date').value;
    const body = {
        idClient: parseInt(document.getElementById('d-client').value),
        district: document.getElementById('d-dist').value,
        lieu: document.getElementById('d-lieu').value,
        daty: dateVal ? dateVal + 'T00:00:00' : null
    };
    await fetch('/api/demandes', { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(body) });
    closeModal(); loadDemandes();
}

async function showAddDevisModal() {
    const types = await fetch('/api/type-devis').then(res => res.json());
    const demandes = await fetch('/api/demandes').then(res => res.json());
    openModal("Nouveau Devis", `
        <form onsubmit="saveDevis(event)">
            <label>Type</label><select id="dv-type" class="card" style="width:100%; margin-bottom:1rem;">${types.map(t => `<option value="${t.id}">${t.libelle}</option>`).join('')}</select>
            <label>Demande</label><select id="dv-dem" class="card" style="width:100%; margin-bottom:1rem;">${demandes.map(d => `<option value="${d.id}">#${d.id} - ${d.lieu}</option>`).join('')}</select>
            <label>Montant Initial</label><input type="number" id="dv-mt" step="0.01" value="0" class="card" style="width:100%; margin-bottom:1rem;">
            <label>Date</label><input type="date" id="dv-date" required class="card" style="width:100%; margin-bottom:1rem;">
            <button type="submit" class="btn btn-primary">Creer le Devis</button>
        </form>
    `);
}

async function saveDevis(e) {
    e.preventDefault();
    const body = { idTypeDevis: parseInt(document.getElementById('dv-type').value), idDemande: parseInt(document.getElementById('dv-dem').value), montantTotal: parseFloat(document.getElementById('dv-mt').value), daty: document.getElementById('dv-date').value };
    await fetch('/api/devis', { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(body) });
    closeModal(); loadDevis();
}

function showAddTypeDevisModal() {
    openModal("Ajouter Type Devis", `
        <form onsubmit="saveTypeDevis(event)">
            <label>Libelle</label><input type="text" id="t-lib" required class="card" style="width:100%; margin-bottom:1rem;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
        </form>
    `);
}

async function saveTypeDevis(e) {
    e.preventDefault();
    await fetch('/api/type-devis', { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify({libelle: document.getElementById('t-lib').value}) });
    closeModal(); loadTypeDevis();
}

function showAddDetailModal(idDevis) {
    openModal(`Prestation pour Devis #${idDevis}`, `
        <form onsubmit="saveDetail(event, ${idDevis})">
            <label>Libelle</label><input type="text" id="det-lib" required class="card" style="width:100%; margin-bottom:1rem;">
            <label>Montant</label><input type="number" id="det-mt" step="0.01" required class="card" style="width:100%; margin-bottom:1rem;">
            <button type="submit" class="btn btn-primary">Ajouter la prestation</button>
        </form>
    `);
}

async function saveDetail(e, idDevis) {
    e.preventDefault();
    const body = { idDevis: idDevis, libelle: document.getElementById('det-lib').value, montant: parseFloat(document.getElementById('det-mt').value) };
    await fetch('/api/details-devis', { method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(body) });
    closeModal(); loadDevis();
}

async function viewDetails(idDevis) {
    try {
        const res = await fetch(`/api/details-devis/${idDevis}`);
        if(!res.ok) throw new Error("Erreur de récupération");
        const data = await res.json();
        
        let html = `<table style="width:100%; text-align:left; border-collapse:collapse;">
            <thead><tr style="border-bottom: 1px solid #e2e8f0;">
            <th style="padding:10px;">Libellé</th>
            <th style="padding:10px;">PU</th>
            <th style="padding:10px;">Qtt</th>
            <th style="padding:10px;">Total</th>
            </tr></thead><tbody>`;
            
        data.forEach(det => {
            const pu = parseFloat(det.pu) || 0;
            const qtt = parseInt(det.quantite) || 0;
            const total = (pu * qtt);
            html += `<tr style="border-bottom: 1px solid #f1f5f9;">
                <td style="padding:10px;">${det.libelle}</td>
                <td style="padding:10px;">${pu.toFixed(2)}</td>
                <td style="padding:10px;">${qtt}</td>
                <td style="padding:10px; font-weight:bold;">${total.toFixed(2)}</td>
            </tr>`;
        });
        html += `</tbody></table>`;
        openModal(`Détails du Devis #${idDevis}`, html);
    } catch(err) {
        console.error(err);
        alert("Impossible de charger les détails.");
    }
}

async function loadStats() {
    try {
        const clients = await fetch('/api/clients').then(res => {
            if (!res.ok) throw new Error('Erreur chargement clients');
            return res.json();
        });
        document.getElementById('total-clients').innerText = clients.length;
        
        const demandes = await fetch('/api/demandes').then(res => {
            if (!res.ok) throw new Error('Erreur chargement demandes');
            return res.json();
        });
        document.getElementById('total-demandes').innerText = demandes.length;

        const devis = await fetch('/api/devis').then(res => {
            if (!res.ok) throw new Error('Erreur chargement devis');
            return res.json();
        });
        document.getElementById('total-devis').innerText = devis.length;

        chargerStatistiqueParStatusDahsboard();
    } catch (error) {
        console.error('Erreur API:', error);
        document.getElementById('total-clients').innerText = "Erreur";
        document.getElementById('total-demandes').innerText = "Erreur";
        document.getElementById('total-devis').innerText = "Erreur";
    }
}

async function chargerChiffreAffaireDahsboard() {
    try {
        const response = await fetch('/api/devis/chiffre-affaire');
        const ca_total = await response.json();
        document.getElementById('affichage-ca').innerText = ca_total + " MGA";
    } catch (error) {
        console.error("Erreur lors de la récupération du CA", error);
    }
}

async function chargerStatistiqueParStatusDahsboard() {
    try {
        const response = await fetch('/api/status/stat-status');
        const stats = await response.json();
        const container = document.getElementById('affichage-stat');
        container.innerHTML = `
            <div style="display: flex; flex-wrap: wrap; gap: 0.5rem; justify-content: center; margin-top: 0.5rem;">
                ${stats.map(s => `
                    <div class="badge" 
                         style="cursor: pointer; padding: 0.5rem 1rem; font-size: 0.9rem; background-color: #3b82f6; color: white;" 
                         onclick="viewDemandesByStatus(${s.id}, '${s.libelle}')">
                        ${s.libelle}: <strong>${s.count}</strong>
                    </div>
                `).join('')}
            </div>
        `;
    } catch (error) {
        console.error("Erreur lors de la récupération des statistique par status", error);
        document.getElementById('affichage-stat').innerText = "Erreur";
    }
}

async function checkDemande() {
    const id = document.getElementById('id-demande').value;
    if (!id) return;

    try {
        const res = await fetch(`/api/demandes/${id}`);
        if (!res.ok) throw new Error('Demande non trouvée');
        
        const d = await res.json();
        document.getElementById('client-name').value = d.clientName || 'Inconnu';
        document.getElementById('district').value = d.district || '-';
        document.getElementById('lieu').value = d.lieu || '-';
        
        document.getElementById('id-demande').style.borderColor = "#e2e8f0";
    } catch (err) {
        console.error(err);
        document.getElementById('id-demande').style.borderColor = "red";
        document.getElementById('client-name').value = "Non trouvé";
        document.getElementById('district').value = "";
        document.getElementById('lieu').value = "";
    }
}

async function loadTypeDevisOptions() {
    try {
        const res = await fetch('/api/type-devis');
        if (!res.ok) throw new Error('Erreur');
        const types = await res.json();
        const select = document.getElementById('type-devis-select');

        select.innerHTML = '<option value="">Sélectionnez un type</option>';
        types.forEach(t => {
            const option = document.createElement('option');
            option.value = t.id;
            option.text = t.libelle;
            select.appendChild(option);
        });
    } catch(err) {
        console.error("Erreur chargement types devis", err);
    }
}

function addRow() {
    const tbody = document.getElementById('details-body');
    const tr = document.createElement('tr');
    tr.style.borderBottom = "1px solid #f1f5f9";
    
    tr.innerHTML = `
        <td style="padding: 10px;"><input type="text" class="form-control row-libelle" placeholder="Ex: Forage 10m" required></td>
        <td style="padding: 10px;"><input type="number" class="form-control row-pu" step="0.01" min="0" value="0" oninput="calculateTotal()" required></td>
        <td style="padding: 10px;"><input type="number" class="form-control row-qtt" min="1" value="1" oninput="calculateTotal()" required></td>
        <td style="padding: 10px; font-weight: bold;"><span class="row-total">0.00</span></td>
        <td style="padding: 10px;"><button type="button" class="btn" style="background-color: #ef4444; color: white; padding: 5px 10px;" onclick="removeRow(this)">X</button></td>
    `;
    tbody.appendChild(tr);
    calculateTotal();
}

function removeRow(btn) {
    const tr = btn.closest('tr');
    tr.remove();
    calculateTotal();
}

function calculateTotal() {
    let globalTotal = 0;
    const rows = document.querySelectorAll('#details-body tr');
    
    rows.forEach(row => {
        const pu = parseFloat(row.querySelector('.row-pu').value) || 0;
        const qtt = parseFloat(row.querySelector('.row-qtt').value) || 0;
        const totalLigne = pu * qtt;
        
        row.querySelector('.row-total').innerText = totalLigne.toFixed(2);
        globalTotal += totalLigne;
    });
    
    document.getElementById('montant-total').innerText = globalTotal.toFixed(2);
}

async function submitDevis() {
    const idDemande = document.getElementById('id-demande').value;
    const typeDevis = document.getElementById('type-devis-select').value;
    
    if(!idDemande || !typeDevis) {
        alert("Veuillez remplir l'ID demande et séléctionner un type de devis");
        return;
    }

    const prestations = [];
    document.querySelectorAll('#details-body tr').forEach(row => {
        const libELLE = row.querySelector('.row-libelle').value;
        const pu = parseFloat(row.querySelector('.row-pu').value) || 0;
        const qtt = parseFloat(row.querySelector('.row-qtt').value) || 0;
        if(libELLE && pu >= 0 && qtt > 0) {
            prestations.push({ libelle: libELLE, pu: pu, quantite: qtt });
        }
    });

    if(prestations.length === 0) {
        alert("Ajoutez au moins une prestation valide (Libellé, PU, Quantité > 0)");
        return;
    }

    const payload = {
        idDemande: parseInt(idDemande),
        idTypeDevis: parseInt(typeDevis),
        prestations: prestations
    };

    try {
        const res = await fetch('/api/devis', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(payload)
        });
        if(!res.ok) throw new Error("Erreur lors de l'enregistrement");
        alert("Devis enregistré avec succès !");
        
        // Vider le formulaire et retourner à la liste
        document.getElementById('id-demande').value = "";
        document.getElementById('type-devis-select').value = "";
        document.getElementById('details-body').innerHTML = "";
        addRow();
        calculateTotal();
        showPage('devis');
    } catch(err) {
        console.error(err);
        alert("Une erreur est survenue lors de l'enregistrement.");
    }
}
async function loadStatusHistory(filter = null) {
    let url = '/api/demande-status';
    if (filter && filter.type === 'demande') {
        url = `/api/demande-status?idDemande=${filter.id}`;
    }
    try {
        const data = await fetch(url).then(res => res.json());
        const statuses = await fetch('/api/status').then(res => res.json());
        const statusMap = statuses.reduce((acc, s) => ({ ...acc, [s.id]: s.libelle }), {});

        document.getElementById('tbody-status').innerHTML = data.map(s => `
            <tr>
                <td>${new Date(s.daty).toLocaleDateString()}</td>
                <td>Demande #${s.idDemande}</td>
                <td>${s.clientName || '-'}</td>
                <td>${s.district || '-'}</td>
                <td>${s.lieu || '-'}</td>
                <td><span class="badge">${statusMap[s.idStatus] || s.idStatus}</span></td>
                <td>${s.observation || '-'}</td>
                <td>
                    <button class="btn btn-sm" onclick="viewDemandeLifeCycle(${s.idDemande})">Cycle</button>
                    <button class="btn btn-sm btn-outline-primary" onclick="openEditStatusModal(${s.id}, '${s.observation || ''}')">Modifier</button>
                    <button class="btn btn-sm btn-outline-primary" style="background-color: #ef4444; color: white; border: none; margin-left: 5px;" onclick="deleteStatus(${s.id})">Supprimer</button>
                </td>
            </tr>
        `).join('');
    } catch (err) {
        console.error("Erreur lors du chargement de l'historique", err);
    }
}

async function loadStatusOptions() {
    try {
        const data = await fetch('/api/status').then(res => res.json());
        const select = document.getElementById('s-status');
        select.innerHTML = data.map(s => `<option value="${s.id}">${s.libelle}</option>`).join('');
    } catch (err) {
        console.error("Erreur chargement options statuts", err);
    }
}

async function submitStatus(e) {
    e.preventDefault();
    const payload = {
        idDemande: parseInt(document.getElementById('s-demande').value),
        idStatus: parseInt(document.getElementById('s-status').value),
        observation: document.getElementById('s-obs').value,
        daty: document.getElementById('s-date').value
    };

    try {
        const res = await fetch('/api/demande-status', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(payload)
        });
        if (!res.ok) throw new Error("Erreur");
        alert("Statut ajouté !");
        showPage('status-history');
    } catch (err) {
        alert("Une erreur est survenue lors de l'ajout.");
    }
}

function openEditStatusModal(id, currentObs) {
    openModal("Modifier l'observation", `
        <div class="form-group">
            <label>Date et heure</label>
            <input type="datetime-local" id="edit-date" class="form-control" value="${currentObs}">
        </div>
        <div class="form-group">
            <label>Nouvelle Observation</label>
            <textarea id="edit-obs" class="form-control" rows="4" style="width: 100%; margin-top: 10px;">${currentObs}</textarea>
        </div>
        <div style="margin-top: 20px; text-align: right;">
            <button class="btn btn-primary" onclick="saveUpdatedObservation(${id})">Sauvegarder</button>
        </div>
    `);
}

async function saveUpdatedObservation(id) {
    const newObs = document.getElementById('edit-obs').value;
    try {
        const res = await fetch(`/api/demande-status/${id}/observation`, {
            method: 'PUT',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(newObs)
        });
        if (!res.ok) throw new Error("Erreur server");
        closeModal();
        loadStatusHistory(document.getElementById('filter-demande')?.value);
    } catch (err) {
        alert("Erreur lors de la mise à jour.");
    }
}

async function deleteStatus(id) {
    if (!confirm(`Supprimer le statut #${id} ? Cette action est irréversible.`)) return;
    try {
        const res = await fetch(`/api/demande-status/${id}`, { method: 'DELETE' });
        if (!res.ok) throw new Error("Erreur serveur");
        loadStatusHistory(document.getElementById('filter-demande')?.value);
    } catch (err) {
        alert("Erreur lors de la suppression.");
    }
}

function goBack() {
    if (historyStack.length > 0) {
        const prevState = historyStack.pop();
        currentFilter = prevState.filter;
        currentFilterSetInternally = true;
        showPage(prevState.page, false);
    }
}

async function viewDemandeLifeCycle(idDemande) {
    try {
        const historyRes = await fetch(`/api/demande-status?idDemande=${idDemande}`);
        const historyData = await historyRes.json();
        
        const statusesRes = await fetch('/api/status');
        const statuses = await statusesRes.json();
        const statusMap = statuses.reduce((acc, s) => ({ ...acc, [s.id]: s.libelle }), {});

        let timelineHtml = '<div class="timeline">';
        
        if (historyData.length === 0) {
            timelineHtml += '<p>Aucun historique pour cette demande.</p>';
        } else {
            // Trier par date pour le cycle de vie (chronologique)
            historyData.sort((a, b) => new Date(a.daty) - new Date(b.daty));
            
            historyData.forEach(s => {
                timelineHtml += `
                    <div class="timeline-item">
                        <div class="timeline-dot"></div>
                        <div class="timeline-content">
                            <div class="timeline-date">${new Date(s.daty).toLocaleString()}</div>
                            <div class="timeline-status">${statusMap[s.idStatus] || s.idStatus}</div>
                            <div class="timeline-obs">${s.observation || 'Aucune observation'}</div>
                        </div>
                    </div>
                `;
            });
        }
        
        timelineHtml += '</div>';
        
        openModal(`Cycle de vie - Demande #${idDemande}`, timelineHtml);
    } catch (error) {
        console.error("Erreur cycle de vie:", error);
        alert("Erreur lors du chargement du cycle de vie.");
    }
}
