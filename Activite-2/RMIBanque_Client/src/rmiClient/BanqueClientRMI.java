package rmiClient;

import java.rmi.Naming;
import java.util.Date;

import metier.Compte;
import rmiService.IBanque;

/**
 * Étape 4 : version "classique" du client (Naming.lookup).
 * À lancer avec BanqueServerRMI. La version JNDI est BanqueClient.
 */
public class BanqueClientRMI {

    public static void main(String[] args) {
        try {
            IBanque stub = (IBanque) Naming.lookup("rmi://localhost:1099/BanqueService");
            System.out.println("[Client RMI] Référence obtenue via Naming.lookup()");

            System.out.println(stub.creerCompte(new Compte(1, 1000.0, new Date())));
            System.out.println(stub.creerCompte(new Compte(2, 2500.5, new Date())));
            System.out.println(stub.creerCompte(new Compte(1, 300.0, new Date())));   // code déjà existant

            System.out.println(stub.getInfoCompte(1));
            System.out.println(stub.getInfoCompte(2));
            System.out.println(stub.getInfoCompte(99));                              // compte inexistant
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
