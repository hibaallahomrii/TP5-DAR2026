package rmiService;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface distante du service de conversion de devises.
 * Elle étend Remote et chaque méthode déclare RemoteException.
 */
public interface IConversion extends Remote {

    /**
     * Convertit un montant en euros vers le dinar tunisien.
     * @param mt montant en euros
     * @return montant équivalent en dinars
     */
    double convertirMontant(double mt) throws RemoteException;
}
