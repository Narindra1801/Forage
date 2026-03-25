# Résumé des Opérations CRUD

Ce document récapitule les fonctionnalités CRUD (Create, Read, Update, Delete) implémentées dans l'application de gestion de forage.

## 1. Client (`ClientController`, `ClientService`)
Gestion des informations relatives aux clients.
- **`getAllClients()`** : Récupère la liste complète des clients enregistrés en base de données.
- **`createClient(Client client)`** : Enregistre un nouveau client dans le système.

## 2. Demande (`DemandeController`, `DemandeService`)
Gestion des demandes de service de forage.
- **`getAllDemandes()`** : Retourne la liste de toutes les demandes de forage.
- **`createDemande(Demande demande)`** : Permet de soumettre une nouvelle demande.

## 3. Statut de Demande (`DemandeStatusController`, `DemandeStatusService`)
Suivi de l'évolution de l'état des demandes.
- **`updateStatus(int idStatus)`** : Enregistre un changement d'état pour une demande avec la date actuelle. En interne, cela insère une nouvelle ligne dans la table de suivi des statuts.

## 4. Devis (`DevisController`, `DevisService`)
Gestion des devis associés aux demandes.
- **`getAllDevis()`** : Liste tous les devis générés.
- **`createDevis(Devis devis)`** : Crée un nouveau devis dans le système.

## 5. Détails du Devis (`DetailsDevisController`, `DetailsDevisService`)
Gestion des lignes de détails pour chaque devis.
- **`getDetailsByDevis(int idDevis)`** : Récupère tous les détails (prestations, coûts) rattachés à un devis spécifique via son identifiant.
- **`createDetailsDevis(DetailsDevis detail)`** : Ajoute une ligne de détail à un devis existant.

## 6. Référentiel des Statuts (`StatusController`, `StatusService`)
- **`getAllStatus()`** : Fournit la liste des différents statuts possibles (ex: En attente, Validé, Terminé).

## 7. Type de Devis (`TypeDevisController`, `TypeDevisService`)
- **`getAllTypeDevis()`** : Récupère les différentes catégories de devis.
- **`createTypeDevis(TypeDevis typeDevis)`** : Ajoute une nouvelle catégorie de devis au référentiel.

---
*Note : Toutes les opérations de lecture utilisent `repository.findAll()` et les opérations de création utilisent `repository.save()` (ou un `INSERT` SQL manuel via JDBC pour certaines entités).*

## 8. Logique Frontend (`app.js`)
L'interface utilisateur communique avec l'API via des fonctions asynchrones utilisant `fetch`.

### Chargement des données (Read)
- **`loadClients()`**, **`loadDemandes()`**, **`loadTypeDevis()`**, **`loadDevis()`** : Appellent les endpoints GET respectifs et mettent à jour le DOM pour afficher les tableaux de données.
- **`viewDetails(idDevis)`** : Récupère les détails d'un devis spécifique et les affiche dans une fenêtre modale.
- **`loadStats()`** : Récupère les listes de clients et demandes pour afficher les compteurs sur le dashboard.

### Enregistrement des données (Create)
- **`saveClient(e)`**, **`saveDemande(e)`**, **`saveDevis(e)`**, **`saveTypeDevis(e)`**, **`saveDetail(e, idDevis)`** : Récupèrent les données des formulaires et envoient une requête POST JSON à l'API. Après succès, la modale est fermée et la liste correspondante est rafraîchie.

### Navigation et Affichage
- **`showPage(page)`** : Gère l'affichage dynamique des différentes sections (Dashboard, Clients, etc.) sans recharger la page.
- **`openModal(title, html)`** / **`closeModal()`** : Gèrent l'affichage des formulaires et détails en surimpression.

---

# Explications Ligne par Ligne des Fonctions Clés

Voici une analyse détaillée de quelques fonctions représentatives de chaque couche de l'application.

## 1. Backend : Controller (Exemple : `DevisController.addDevis`)
```java
@PostMapping // 1. Définit que cette méthode gère les requêtes HTTP POST (Création)
public void addDevis(@RequestBody Devis devis) { // 2. Convertit le JSON reçu en objet Java 'Devis'
    devisService.createDevis(devis); // 3. Appelle le service pour enregistrer l'objet
}
```

## 2. Backend : Repository (Exemple : `DemandeStatusRepository.updateStatus`)
C'est ici qu'on communique directement avec la base de données via JDBC.
```java
public void updateStatus(int idStatus, Date daty) {
    String sql = "INSERT INTO t_demande_status (id_status, daty) VALUES (?, ?)"; // 1. Requête SQL d'insertion
    try (Connection conn = dbconnexion.getConnection(); // 2. Établit la connexion à la base
         PreparedStatement pstmt = conn.prepareStatement(sql)) { // 3. Prépare la requête (sécurisé)
        pstmt.setInt(1, idStatus); // 4. Remplace le 1er '?' par l'identifiant du statut
        pstmt.setDate(2, daty); // 5. Remplace le 2ème '?' par la date fournie
        pstmt.executeUpdate(); // 6. Exécute l'insertion dans la table
    } catch (SQLException e) { // 7. Capture les erreurs de base de données
        e.printStackTrace(); // 8. Affiche l'erreur pour aider au débogage
    }
}
```

## 3. Frontend : JavaScript (Exemple : `app.js:saveClient`)
Cette fonction asynchrone permet d'envoyer les données du navigateur vers le serveur.
```javascript
async function saveClient(e) { // 1. Déclare une fonction asynchrone (non-bloquante)
    e.preventDefault(); // 2. Empêche le formulaire de recharger toute la page
    const body = { // 3. Création de l'objet à envoyer à partir des champs HTML
        nom: document.getElementById('c-nom').value,
        contact: document.getElementById('c-contact').value 
    };
    await fetch('/api/clients', { // 4. "fetch" envoie la requête HTTP au serveur
        method: 'POST', // 5. Utilise la méthode POST pour la création
        headers: {'Content-Type': 'application/json'}, // 6. Précise le format JSON
        body: JSON.stringify(body) // 7. Transforme l'objet JS en chaîne JSON
    });
    closeModal(); // 8. Ferme la fenêtre pop-up
    loadClients(); // 9. Rafraîchit automatiquement la liste affichée
}
```

---
*Ces explications détaillent le rôle précis de chaque instruction pour assurer le bon fonctionnement du système CRUD.*

---

# Guide des Commandes Git

Voici les commandes essentielles pour gérer votre projet :

```bash
# Voir l'état des fichiers
git status

# Ajouter toutes les modifications
git add .

# Enregistrer les modifications avec un message
git commit -m "votre message ici"

# Envoyer les modifications vers GitHub
git push origin develop

# Récupérer les dernières modifications du serveur
git pull origin develop

# Voir l'historique des commits
git log --oneline

# Créer une nouvelle branche et basculer dessus
git checkout -b nom_de_ma_branche

# Basculer vers une branche existante
git checkout nom_de_la_branche

# Voir la liste des branches
git branch
```


