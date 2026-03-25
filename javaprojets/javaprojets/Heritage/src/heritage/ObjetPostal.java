package heritage;
public abstract class ObjetPostal {


    protected String origine;
    private String destination, codePostal;
    private double poids;
    private double volume;
    private Taux taux;
    public ObjetPostal(String origine,String destination,String codePostal, double poids, double volume, Taux taux) {
        this.origine = origine;
        this.destination = destination;
        this.poids = poids;
        this.volume = volume;
        this.taux = taux;
        this.codePostal = codePostal;

    }

    public ObjetPostal() {

    }

    public String toString(){
        return "origine: "+ origine+ "\ndestination: "+ destination
                + "\npoids: "+ poids+ "\nvolume: "+ volume
                +"\nTaux:"+ taux.name();
    }

    abstract double tarifBase();

    public double tarifAffranchissement(){
        double tarifBase= tarifBase();
        if (taux == Taux.moyen) tarifBase+=0.5;
        else if (taux.name().equals("fort"))  tarifBase+=1.5;
        return tarifBase;
    }
    public double tarifRemboursement(){
        double tarif=0;
        if (taux.name() == "faible") tarif = 0;
        return tarif;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        if (volume > 0)
            this.volume = volume;
        else
            System.out.println("Un volume doit être strictement positif");
    }

    public String getOrigine() {
        return origine;
    }

    public void setOrigine(String origine) {
        this.origine = origine;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        if (poids > 0)
            this.poids = poids;
        else
            System.out.println("Un poids doit être strictement positif");
    }

    public Taux getTaux() {
        return taux;
    }

    public void setTaux(Taux taux) {
        this.taux = taux;
    }
    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }
}
