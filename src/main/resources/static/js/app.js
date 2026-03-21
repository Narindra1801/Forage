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
                <div class="header">
                    <h3>Bienvenue sur Forage Admin</h3>
                </div>
                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1rem;">
                    <div class="card" style="background: #eff6ff">
                        <h4>Total Clients</h4>
                        <h2 id="total-clients">...</h2>
                    </div>
                    <div class="card" style="background: #f0fdf4">
                        <h4>Total Devis</h4>
                        <h2 id="total-devis">...</h2>
                    </div>
                </div>
            `;
            loadStats();
            break;
        case 'clients':
            title.innerText = "Gestion des Clients";
            content.innerHTML = `
                <div class="header">
                    <h3>Liste des Clients</h3>
                    <button class="btn btn-primary" onclick="showAddClientModal()">+ Ajouter un client</button>
                </div>
                <table id="table-clients">
                    <thead>
                        <tr>
                            <th>Nom</th>
                            <th>Contact</th>
                        </tr>
                    </thead>
                    <tbody></tbody>
                </table>
            `;
            loadClients();
            break;
        case 'devis':
            title.innerText = "Gestion des Devis";
            content.innerHTML = `
                <h3>Liste des Devis</h3>
                <table id="table-devis">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Date</th>
                            <th>Montant</th>
                        </tr>
                    </thead>
                    <tbody></tbody>
                </table>
            `;
            loadDevis();
            break;
    }
}

function updateNavStatus() {
    document.querySelectorAll('nav a').forEach(a => {
        a.classList.remove('active');
        if (a.innerText.toLowerCase().includes(currentPage)) {
            a.classList.add('active');
        }
    });
}

// API Calls
async function loadClients() {
    try {
        const res = await fetch('/api/clients');
        const data = await res.json();
        const tbody = document.querySelector('#table-clients tbody');
        tbody.innerHTML = data.map(c => `
            <tr>
                <td>${c.nom}</td>
                <td>${c.contact}</td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}

async function loadDevis() {
    try {
        const res = await fetch('/api/devis');
        const data = await res.json();
        const tbody = document.querySelector('#table-devis tbody');
        tbody.innerHTML = data.map(d => `
            <tr>
                <td>${d.id}</td>
                <td>${new Date(d.dateCreation).toLocaleDateString()}</td>
                <td>${d.montantTotal} €</td>
            </tr>
        `).join('');
    } catch (e) { console.error(e); }
}

async function loadStats() {
    try {
        const resClients = await fetch('/api/clients');
        const clients = await resClients.json();
        document.getElementById('total-clients').innerText = clients.length;

        const resDevis = await fetch('/api/devis');
        const devis = await resDevis.json();
        document.getElementById('total-devis').innerText = devis.length;
    } catch (e) { console.error(e); }
}
