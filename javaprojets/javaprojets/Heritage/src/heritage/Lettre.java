package heritage;

public class Lettre extends ObjetPostal{

    private static double TARIF_BASE_LETTRE = 0.5; // attribut de classe

    private boolean  status;
    public Lettre(String origine,String destination, String codePostal, double poids, double volume, Taux taux, Boolean status){
        super( origine, destination,codePostal,   poids,  volume,  taux);
    this.status= status;}

    public Lettre(){
        super();
        this.status= false;
    }

    public String toString(){
        return super.toString() + "\nstatus: " + status
                + "\n------------------"+ this.getTaux();
    }
    public double tarifAffranchissement(){
        double tarif = super.tarifAffranchissement();
        if (status)  tarif+= 0.3;
        return tarif;
    }
    public double tarifBase(){
        return TARIF_BASE_LETTRE;
    }
public double tarifRemboursement(){
        double tarif= 0.0;
        if (getTaux().name()== "moyen") tarif= 1.5;
        else if (getTaux().name()=="Fort") tarif = 1.5;
        else tarif= super.tarifRemboursement();
        return tarif;
}
    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

}
