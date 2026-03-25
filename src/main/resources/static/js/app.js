let currentPage = 'dashboard';

document.addEventListener('DOMContentLoaded', () => {
    showPage('dashboard');
});

function showPage(page) {
    currentPage = page;
    updateNavStatus();
    const content = document.getElementById('content');
    const title = document.getElementById('page-title');

    switch(page) {
        case 'dashboard':
            title.innerText = "Dashboard";
            content.innerHTML = `
                <div class="header"><h3>Bienvenue sur Forage Admin</h3></div>
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1rem;">
                    <div class="card" style="background: #eff6ff"><h4>Total Clients</h4><h2 id="total-clients">...</h2></div>
                    <div class="card" style="background: #f1f5f9"><h4>Total Demandes</h4><h2 id="total-demandes">...</h2></div>
                </div>
            `;
            loadStats();
            break;
        case 'clients':
            title.innerText = "Gestion des Clients";
            content.innerHTML = `
                <div class="header"><h3>Liste des Clients</h3><button class="btn btn-primary" onclick="showAddClientModal()">+ Ajouter</button></div>
                <table><thead><tr><th>ID</th><th>Nom</th><th>Contact</th></tr></thead><tbody id="tbody-clients"></tbody></table>
            `;
            loadClients();
            break;
        case 'demandes':
            title.innerText = "Suivi des Demandes";
            content.innerHTML = `
                <div class="header"><h3>Liste des Demandes</h3><button class="btn btn-primary" onclick="showAddDemandeModal()">+ Ajouter</button></div>
                <table><thead><tr><th>ID</th><th>Client</th><th>District</th><th>Lieu</th><th>Date</th><th>Statut</th></tr></thead><tbody id="tbody-demandes"></tbody></table>
            `;
            loadDemandes();
            break;
        case 'type-devis':
            title.innerText = "Types de Devis";
            content.innerHTML = `
                <div class="header"><h3>Types de Devis</h3><button class="btn btn-primary" onclick="showAddTypeDevisModal()">+ Ajouter</button></div>
                <table><thead><tr><th>ID</th><th>Libelle</th></tr></thead><tbody id="tbody-type-devis"></tbody></table>
            `;
            loadTypeDevis();
            break;
        case 'devis':
            title.innerText = "Gestion des Devis";
            content.innerHTML = `
                <div class="header"><h3>Liste des Devis</h3><button class="btn btn-primary" onclick="showAddDevisModal()">+ Nouveau Devis</button></div>
                <table><thead><tr><th>ID</th><th>Type</th><th>Demande</th><th>Date</th><th>Montant</th><th>Actions</th></tr></thead><tbody id="tbody-devis"></tbody></table>
            `;
            loadDevis();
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
    document.getElementById('tbody-clients').innerHTML = data.map(c => `<tr><td>${c.id}</td><td>${c.nom}</td><td>${c.contact}</td></tr>`).join('');
}
async function loadDemandes() {
    const data = await fetch('/api/demandes').then(res => res.json());
    document.getElementById('tbody-demandes').innerHTML = data.map(d => `
        <tr>
            <td>${d.id}</td>
            <td>${d.clientName || 'Inconnu'}</td>
            <td>${d.district}</td>
            <td>${d.lieu}</td>
            <td>${new Date(d.daty).toLocaleDateString()}</td>
            <td><span class="badge">${d.status || 'N/A'}</span></td>
        </tr>
    `).join('');
}
async function loadTypeDevis() {
    const data = await fetch('/api/type-devis').then(res => res.json());
    document.getElementById('tbody-type-devis').innerHTML = data.map(t => `<tr><td>${t.id}</td><td>${t.libelle}</td></tr>`).join('');
}
async function loadDevis() {
    const data = await fetch('/api/devis').then(res => res.json());
    document.getElementById('tbody-devis').innerHTML = data.map(d => `
        <tr><td>${d.id}</td><td>#${d.idTypeDevis}</td><td>#${d.idDemande}</td><td>${new Date(d.daty).toLocaleDateString()}</td><td>${d.montantTotal} €</td>
        <td><button class="btn" onclick="viewDetails(${d.id})">Details</button> <button class="btn btn-primary" onclick="showAddDetailModal(${d.id})">+ Prestation</button></td></tr>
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
    const body = { idClient: parseInt(document.getElementById('d-client').value), district: document.getElementById('d-dist').value, lieu: document.getElementById('d-lieu').value, daty: document.getElementById('d-date').value };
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
    const data = await fetch(`/api/details-devis/${idDevis}`).then(res => res.json());
    let html = `<table><thead><tr><th>Libelle</th><th>Montant</th></tr></thead><tbody>`;
    html += data.map(det => `<tr><td>${det.libelle}</td><td>${det.montant} €</td></tr>`).join('');
    html += `</tbody></table>`;
    openModal(`Details du Devis #${idDevis}`, html);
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
    } catch (error) {
        console.error('Erreur API:', error);
        document.getElementById('total-clients').innerText = "Erreur";
        document.getElementById('total-demandes').innerText = "Erreur";
    }
}
