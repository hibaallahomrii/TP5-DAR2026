package metier;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Compte bancaire sérialisable (transmis par valeur entre client et serveur).
 */
public class Compte implements Serializable {

    private static final long serialVersionUID = 1L;

    private int code;
    private double solde;
    private Date dateCreation;

    public Compte() {
    }

    public Compte(int code, double solde, Date dateCreation) {
        this.code = code;
        this.solde = solde;
        this.dateCreation = dateCreation;
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    @Override
    public String toString() {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return "Compte [code=" + code + ", solde=" + solde + ", dateCreation="
                + (dateCreation == null ? "null" : f.format(dateCreation)) + "]";
    }
}
