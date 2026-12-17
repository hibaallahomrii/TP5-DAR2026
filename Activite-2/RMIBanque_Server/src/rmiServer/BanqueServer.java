package rmiServer;

import java.rmi.registry.LocateRegistry;

import javax.naming.Context;
import javax.naming.InitialContext;

import rmiService.BanqueImpl;

/**
 * Étape 5 : serveur utilisant JNDI pour l'enregistrement (binding).
 * La configuration JNDI est lue depuis src/jndi.properties :
 *   java.naming.factory.initial=com.sun.jndi.rmi.registry.RegistryContextFactory
 *   java.naming.provider.url=rmi://localhost:1099
 */
public class BanqueServer {

    public static void main(String[] args) {
        try {
            // Le registre RMI doit exister : JNDI s'appuie dessus
            LocateRegistry.createRegistry(1099);
            System.out.println("[Serveur JNDI] RMI Registry démarré sur le port 1099");

            // Création de l'objet distant
            BanqueImpl od = new BanqueImpl();

            // Contexte JNDI (configuré par jndi.properties)
            Context ctx = new InitialContext();
            ctx.rebind("BanqueService", od);

            System.out.println("[Serveur JNDI] Objet BanqueImpl enregistré via JNDI sous le nom : BanqueService");
            System.out.println("[Serveur JNDI] Provider URL : " + ctx.getEnvironment().get(Context.PROVIDER_URL));
            System.out.println("[Serveur JNDI] En attente des clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
