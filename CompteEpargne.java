package com.smartbank.app;

public class CompteEpargne extends Compte {
    private double tauxInteret;

    public CompteEpargne(String numero, String titulaire, double solde, double taux) {
        super(numero, titulaire, solde);
        this.tauxInteret = taux;
    }

    public void calculerInteret() {
        double interets = solde * tauxInteret;
        this.solde += interets;
        System.out.println("Intérêts ajoutés : " + interets);
    }

    @Override
    public void retirer(double montant) {
        // Retrait interdit si le solde devient négatif
        if (montant > 0 && solde >= montant) {
            this.solde -= montant;
        } else {
            System.out.println("Retrait refusé : Solde insuffisant (Compte Épargne).");
        }
    }
}