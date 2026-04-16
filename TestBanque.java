package com.smartbank.app;

public class TestBanque {
    public static void main(String[] args) {
        
        // 1. Création d'un tableau polymorphe de type Compte
        // Ce tableau peut contenir n'importe quel objet qui hérite de Compte
        Compte[] mesComptes = new Compte[4];

        // 2. Initialisation avec différents types de comptes (Section 5 du TP)
        mesComptes[0] = new CompteCourant("CC01", "Maymouna", 2500, 500);
        mesComptes[1] = new CompteEpargne("CE01", "Ahmed", 4000, 0.05);
        mesComptes[2] = new ComptePremium("CP01", "Sara", 15000, 2000);
        mesComptes[3] = new CompteCourant("CC02", "Walid", 1200, 300);

        System.out.println("=== Exécution des opérations sur tous les comptes ===");

        // 3. Parcourir le tableau et appeler les méthodes (Polymorphisme)
        for (Compte c : mesComptes) {
            c.deposer(200); // Dépôt commun
            c.retirer(500); // Le comportement change selon le type de compte réel
            c.afficher();   // Appelle la version redéfinie si elle existe
            
            // 4. Filtrage par type : Afficher uniquement les comptes épargne (Section 6)
            if (c instanceof CompteEpargne) {
                System.out.println("-> [Action Spécifique] Calcul des intérêts pour ce compte épargne...");
                ((CompteEpargne) c).calculerInteret();
                c.afficher(); // Afficher après ajout des intérêts
            }
            System.out.println("--------------------------------------------------");
        }
    }
}