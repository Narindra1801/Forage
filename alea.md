# Possibilités d'Implémentation de l'Aléa (Forage) - Avec Codes

Voici des exemples concrets de code pour chaque scénario d'aléa.

## 1. Génération de Données de Test (Java)
Ce service permet de générer des clients et des demandes aléatoires pour remplir ta base de données.

```java
import com.example.forage.model.Client;
import com.example.forage.model.Demande;
import java.util.Random;
import java.time.LocalDateTime;

public class AleaService {
    private Random random = new Random();
    
    private String[] noms = {"Jean Dupont", "Marie Rakoto", "Paul Durand", "Alice Randria"};
    private String[] districts = {"Antananarivo", "Antsirabe", "Tamatave", "Majunga"};
    private String[] lieux = {"Centre Ville", "Périphérie", "Zone Industrielle", "Village Sud"};

    // Générer un client aléatoire
    public Client generateRandomClient() {
        Client c = new Client();
        c.setNom(noms[random.nextInt(noms.length)]);
        c.setContact("+261 34 " + (1000000 + random.nextInt(8999999)));
        return c;
    }

    // Générer une demande aléatoire pour un client donné
    public Demande generateRandomDemande(int idClient) {
        Demande d = new Demande();
        d.setIdClient(idClient);
        d.setDistrict(districts[random.nextInt(districts.length)]);
        d.setLieu(lieux[random.nextInt(lieux.length)]);
        d.setDaty(LocalDateTime.now().minusDays(random.nextInt(30))); // Date dans les 30 derniers jours
        return d;
    }
}
```

## 2. Simulation d'Aléa de Coût (Risque de Chantier)
Tu peux utiliser cette logique dans ton `DevisService` pour ajouter du piment aux calculs.

```java
public double appliquerAleaRisque(double montantBase) {
    double probabiliteRisque = 0.3; // 30% de chance d'avoir un imprévu
    
    if (random.nextDouble() < probabiliteRisque) {
        // Ajoute entre 5% et 20% au montant initial
        double surcout = 0.05 + (0.15 * random.nextDouble());
        return montantBase * (1 + surcout);
    }
    return montantBase;
}
```

## 3. Simulation Frontend (JavaScript)
Pour tester ton dashboard sans changer la base de données, tu peux injecter des "fausses" données via la console ou un bouton de test.

```javascript
// Fonction pour simuler une nouvelle demande arrivant en temps réel
function simulateNewDemande() {
    const districts = ["Atsimondrano", "Avaradrano", "Ambohidratrimo"];
    const fakeDemande = {
        id: Math.floor(Math.random() * 1000),
        client_name: "Client Aléatoire",
        district: districts[Math.floor(Math.random() * districts.length)],
        status_name: "En Attente",
        daty: new Date().toISOString()
    };
    
    console.log("Nouvelle demande simulée :", fakeDemande);
    // Ici, tu peux appeler tes fonctions de rendu comme renderDemandes([fakeDemande], true)
}
```

## 4. SQL Random (Peupler la base rapidement)
Si tu veux remplir ta table `t_client` directement en SQL :

```sql
INSERT INTO t_client (nom, contact)
SELECT 
    'Client_' || i, 
    '034' || floor(random() * 10000000)::text
FROM generate_series(1, 50) s(i);
```

---
**Conseil** : Utilise l'aléa surtout pour le **Stress Test** de ton Dashboard (voir comment il se comporte avec 1000 demandes).
