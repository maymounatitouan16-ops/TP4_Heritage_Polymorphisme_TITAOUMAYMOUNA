package com.smartbank.app;

public class ComptePremium extends Compte {
    private double plafondRetrait;

    public ComptePremium(String numero, String titulaire, double solde, double plafond) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafond;
    }

    @Override
    public void retirer(double montant) {
        if (montant > plafondRetrait) {
            System.out.println("Retrait refusé : Le montant dépasse le plafond de " + plafondRetrait);
        } else {
            super.retirer(montant);
        }
    }
}