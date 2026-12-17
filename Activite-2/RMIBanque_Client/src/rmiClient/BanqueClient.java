package rmiClient;

import java.util.Date;

import javax.naming.Context;
import javax.naming.InitialContext;

import metier.Compte;
import rmiService.IBanque;

/**
 * Étape 5 : client utilisant JNDI pour la recherche (lookup) de l'objet distant,
 * au lieu de Naming.lookup(). La configuration est lue depuis src/jndi.properties.
 */
public class BanqueClient {

    public static void main(String[] args) {
        try {
            Context ctx = new InitialContext();
            IBanque stub = (IBanque) ctx.lookup("BanqueService");
            System.out.println("[Client JNDI] Référence obtenue via InitialContext.lookup()");

            // Création de comptes
            System.out.println(stub.creerCompte(new Compte(1, 1000.0, new Date())));
            System.out.println(stub.creerCompte(new Compte(2, 2500.5, new Date())));
            System.out.println(stub.creerCompte(new Compte(1, 300.0, new Date())));   // code déjà existant

            // Consultation
            System.out.println(stub.getInfoCompte(1));
            System.out.println(stub.getInfoCompte(2));
            System.out.println(stub.getInfoCompte(99));                              // compte inexistant
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
