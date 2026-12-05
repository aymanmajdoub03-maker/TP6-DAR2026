package service;

import java.util.Map;
import java.util.TreeMap;
import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;

public class BanqueImpl extends IBanqueRemotePOA {
    private final Map<Integer, Compte> comptes = new TreeMap<Integer, Compte>();

    @Override
    public synchronized void creerCompte(Compte cpte) {
        if (cpte == null || cpte.code <= 0 || !montantValide(cpte.solde)) {
            System.out.println("Création refusée : les données du compte sont invalides.");
            return;
        }
        if (comptes.containsKey(cpte.code)) {
            System.out.println("Création refusée : le compte " + cpte.code + " existe déjà.");
            return;
        }
        comptes.put(cpte.code, new Compte(cpte.code, cpte.solde));
        System.out.println("Compte créé : numéro " + cpte.code + ", solde initial " + cpte.solde + " DT.");
    }

    @Override
    public synchronized void verser(float mt, int code) {
        Compte compte = comptes.get(code);
        if (compte == null) {
            System.out.println("Versement refusé : le compte " + code + " est introuvable.");
            return;
        }
        if (!montantValide(mt) || mt == 0 || !montantValide(compte.solde + mt)) {
            System.out.println("Versement refusé : le montant est invalide.");
            return;
        }
        compte.solde += mt;
        System.out.println("Versement effectué. Nouveau solde du compte " + code + " : " + compte.solde + " DT.");
    }

    @Override
    public synchronized void retirer(float mt, int code) {
        Compte compte = comptes.get(code);
        if (compte == null) {
            System.out.println("Retrait refusé : le compte " + code + " est introuvable.");
            return;
        }
        if (!montantValide(mt) || mt == 0) {
            System.out.println("Retrait refusé : le montant est invalide.");
            return;
        }
        if (compte.solde < mt) {
            System.out.println("Retrait refusé : le solde du compte " + code + " est insuffisant.");
            return;
        }
        compte.solde -= mt;
        System.out.println("Retrait effectué. Nouveau solde du compte " + code + " : " + compte.solde + " DT.");
    }

    @Override
    public synchronized Compte getCompte(int code) {
        Compte compte = comptes.get(code);
        if (compte == null) {
            return new Compte(-1, 0);
        }
        return new Compte(compte.code, compte.solde);
    }

    @Override
    public synchronized Compte[] getComptes() {
        Compte[] resultat = new Compte[comptes.size()];
        int index = 0;
        for (Compte compte : comptes.values()) {
            resultat[index++] = new Compte(compte.code, compte.solde);
        }
        return resultat;
    }

    @Override
    public double conversion(float mt) {
        if (!montantValide(mt)) {
            return 0;
        }
        return mt * 3.3;
    }

    private boolean montantValide(float montant) {
        return !Float.isNaN(montant) && !Float.isInfinite(montant) && montant >= 0;
    }
}
