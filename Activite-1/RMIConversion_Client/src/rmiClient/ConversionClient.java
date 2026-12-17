package rmiClient;

import java.rmi.Naming;

import rmiService.IConversion;

/**
 * Application cliente :
 *  - cherche la référence de l'objet distant IConversion dans le RMI Registry
 *  - invoque convertirMontant(500)
 *
 * L'interface IConversion provient de conversionClient.jar (lib/).
 */
public class ConversionClient {

    public static void main(String[] args) {
        try {
            // Recherche de la référence (stub) dans l'annuaire
            IConversion stub = (IConversion) Naming.lookup("rmi://localhost:1099/ConversionService");
            System.out.println("[Client] Référence obtenue : " + stub);

            // Invocation de la méthode distante
            double montant = 500;
            double res = stub.convertirMontant(montant);
            System.out.println("[Client] " + montant + " EUR = " + res + " TND");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
