package rmiService;

import java.rmi.Remote;
import java.rmi.RemoteException;

import metier.Compte;

/**
 * Interface distante du service bancaire.
 */
public interface IBanque extends Remote {

    /** Crée un compte si son code n'existe pas déjà. */
    String creerCompte(Compte c) throws RemoteException;

    /** Retourne les informations d'un compte à partir de son code. */
    String getInfoCompte(int code) throws RemoteException;
}
