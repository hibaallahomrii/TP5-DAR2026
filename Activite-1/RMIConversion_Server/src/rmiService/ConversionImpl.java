package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implémentation du service distant IConversion.
 * En héritant de UnicastRemoteObject, l'objet est exporté automatiquement
 * et peut recevoir des appels distants.
 */
public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    private static final long serialVersionUID = 1L;

    /** Taux de change : 1 EUR = TAUX TND (valeur indicative). */
    private static final double TAUX = 3.4;

    public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        System.out.println("[Serveur] Demande de conversion reçue : " + mt + " EUR");
        double resultat = mt * TAUX;
        System.out.println("[Serveur] Résultat envoyé : " + resultat + " TND");
        return resultat;
    }
}
