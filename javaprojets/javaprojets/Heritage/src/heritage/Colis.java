package heritage;

public class Colis extends ObjetPostal{
    private String declaration;
    private double valeurDeclaree;


    private static double TARIF_BASE_COLIS = 2; // attribut de classe


    public Colis(String origine,String destination,String codePostal,  double poids, double volume, Taux taux,
                 String declaration, double valeurDeclaree ){
        super( origine, destination,codePostal,  poids,  volume,  taux);
        this.declaration = declaration;
        this.valeurDeclaree=valeurDeclaree;
    }


    public String toString(){
        return super.toString()+"\ndeclaration: "+declaration
                +"\nvaleur: "+valeurDeclaree;
    }
    public double tarifAffranchissement(){
        double tarif = super.tarifAffranchissement();
        if (this.getVolume() > 1.0/8) tarif += 3;
        return tarif;
    }
    public double tarifBase(){
        return TARIF_BASE_COLIS;}

    public String getDeclaration() {
        return declaration;
    }

    public void setDeclaration(String declaration) {
        this.declaration = declaration;
    }
    public double getValeurDeclaree() {
        return valeurDeclaree;
    }

    public void setValeurDeclaree(double valeurDeclaree) {
        if (valeurDeclaree >=0 )
            this.valeurDeclaree = valeurDeclaree;
        else System.out.println("la valeur declaree doit etre positive");
    }
    public double tarifRembourssement(){
        double tarif= 0.0;
        if (getTaux().name()== "moyen" ) tarif = valeurDeclaree*0.1;
        else if (getTaux().name()== "Fort") tarif = valeurDeclaree*0.5;
        else super.tarifRemboursement();
        return tarif;
    }
}
