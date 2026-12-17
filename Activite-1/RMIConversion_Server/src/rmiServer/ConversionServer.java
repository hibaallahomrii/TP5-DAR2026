package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.ConversionImpl;

/**
 * Application serveur :
 *  i.   active l'annuaire RMIRegistry (port 1099)
 *  ii.  crée une instance de ConversionImpl
 *  iii. publie la référence de l'objet dans l'annuaire
 */
public class ConversionServer {

    public static void main(String[] args) {
        try {
            // i. Activer l'annuaire RMI Registry
            LocateRegistry.createRegistry(1099);
            System.out.println("[Serveur] RMI Registry démarré sur le port 1099");

            // ii. Créer l'objet distant
            ConversionImpl od = new ConversionImpl();
            System.out.println("[Serveur] Objet distant créé : " + od);

            // iii. Publier la référence dans l'annuaire
            Naming.rebind("rmi://localhost:1099/ConversionService", od);
            System.out.println("[Serveur] Service publié sous le nom : rmi://localhost:1099/ConversionService");
            System.out.println("[Serveur] En attente des clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
