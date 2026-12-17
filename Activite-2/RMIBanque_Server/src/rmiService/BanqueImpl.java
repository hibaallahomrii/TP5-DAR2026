package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import metier.Compte;

/**
 * Implémentation du service bancaire.
 * Tous les comptes sont gérés en mémoire par le serveur central.
 */
public class BanqueImpl extends UnicastRemoteObject implements IBanque {

    private static final long serialVersionUID = 1L;

    private final Map<Integer, Compte> comptes = new ConcurrentHashMap<>();

    public BanqueImpl() throws RemoteException {
        super();
    }

    @Override
    public String creerCompte(Compte c) throws RemoteException {
        if (c == null) {
            return "Erreur : compte invalide.";
        }
        if (c.getDateCreation() == null) {
            c.setDateCreation(new Date());
        }
        Compte existant = comptes.putIfAbsent(c.getCode(), c);
        String msg = (existant == null)
                ? "Compte " + c.getCode() + " créé avec succès (solde initial = " + c.getSolde() + ")."
                : "Erreur : le compte " + c.getCode() + " existe déjà.";
        System.out.println("[Serveur] creerCompte -> " + msg);
        return msg;
    }

    @Override
    public String getInfoCompte(int code) throws RemoteException {
        Compte c = comptes.get(code);
        String msg = (c == null) ? "Aucun compte trouvé avec le code " + code + "." : c.toString();
        System.out.println("[Serveur] getInfoCompte(" + code + ") -> " + msg);
        return msg;
    }
}
