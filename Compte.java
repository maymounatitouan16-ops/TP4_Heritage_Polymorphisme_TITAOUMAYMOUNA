package com.smartbank.app;

public class Compte {
    protected String numero;
    protected String titulaire;
    protected double solde;

    public Compte(String numero, String titulaire, double soldeInitial) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {
        if (montant > 0) this.solde += montant;
    }

    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) this.solde -= montant;
    }

    public void afficher() {
        System.out.println("Numéro: " + numero + " | Titulaire: " + titulaire + " | Solde: " + solde);
    }
}