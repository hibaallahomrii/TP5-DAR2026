package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.BanqueImpl;

/**
 * Étape 4 : version "classique" du serveur (LocateRegistry + Naming).
 * La version finale avec JNDI (Étape 5) se trouve dans BanqueServer.
 */
public class BanqueServerRMI {

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("[Serveur RMI] Registry démarré sur le port 1099");

            BanqueImpl od = new BanqueImpl();
            Naming.rebind("rmi://localhost:1099/BanqueService", od);

            System.out.println("[Serveur RMI] Service publié : rmi://localhost:1099/BanqueService");
            System.out.println("[Serveur RMI] En attente des clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
