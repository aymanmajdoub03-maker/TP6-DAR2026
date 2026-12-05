package corbaClient;

import javax.naming.Context;
import javax.naming.InitialContext;
import corbaBanque.Compte;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            Context contexte = new InitialContext();
            org.omg.CORBA.Object reference = (org.omg.CORBA.Object) contexte.lookup("BanqueService");
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(reference);

            int code = 1001;
            banque.creerCompte(new Compte(code, 500.0f));
            afficherCompte(banque.getCompte(code));

            banque.verser(150.0f, code);
            banque.retirer(50.0f, code);
            afficherCompte(banque.getCompte(code));

            System.out.println("Liste des comptes :");
            Compte[] comptes = banque.getComptes();
            for (Compte compte : comptes) {
                afficherCompte(compte);
            }

            float montantEuros = 100.0f;
            System.out.println(montantEuros + " EUR correspondent à " + banque.conversion(montantEuros) + " DT.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la communication avec le serveur : " + e.getMessage());
        }
    }

    private static void afficherCompte(Compte compte) {
        if (compte == null || compte.code <= 0) {
            System.out.println("Compte introuvable.");
            return;
        }
        System.out.println("Compte " + compte.code + " : " + compte.solde + " DT.");
    }
}
