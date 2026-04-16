package com.smartbank.app;

public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(String numero, String titulaire, double solde, double decouvert) {
        super(numero, titulaire, solde); // Appel du constructeur de la classe mère
        this.decouvertAutorise = decouvert;
    }

    @Override
    public void retirer(double montant) {
        // Autoriser le retrait si le solde + découvert est suffisant
        if (montant > 0 && (solde + decouvertAutorise) >= montant) {
            this.solde -= montant;
            System.out.println("Retrait de " + montant + " effectué sur le compte courant.");
        } else {
            System.out.println("Retrait refusé : Limite du découvert dépassée.");
        }
    }

    @Override
    public void afficher() {
        super.afficher(); // Affiche numéro, titulaire et solde
        System.out.println("Découvert autorisé : " + decouvertAutorise);
    }
}
