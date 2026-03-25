package heritage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SacPostal{
    private ArrayList<ObjetPostal> contenu = new ArrayList<>();
    private double capacite;

    public SacPostal(){
        capacite= 0.5;
    }
    public SacPostal(double capacite){
        this.capacite= capacite;
    }
    /*public ArrayList<ObjetPostal> getContenu(){
        return (ArrayList<ObjetPostal>) Collections.unmodifiableList(contenu);
    }*/
    public List<ObjetPostal> getContenu(){
        return Collections.unmodifiableList(contenu);
    }
    public String  ajouter( ObjetPostal objet){
        if (contenu.contains(objet)) return "Lobjet existe";
        else contenu.add(objet);
        return "objet ajouté";

    }
    public double getVolume(){
        double volume = 0;
        if (contenu.isEmpty()) return 0;
        for (ObjetPostal objet: contenu) {
            volume += objet.getVolume();
        }
        return volume;
    }
    public double getRembourssement(){
        double rembourssement = 0;
        if (contenu.isEmpty()) return 0;
        for (ObjetPostal objet: contenu) {
            rembourssement += objet.tarifRemboursement();
        }
        return rembourssement;
    }
public void creer (String codePostal) {
        SacPostal sac = new SacPostal();
    for (ObjetPostal objet : contenu) {
        if (objet.getCodePostal().equals(codePostal)) sac.ajouter((objet));
    }
}
    public double getCapacite(){return capacite;}
    public void setCapacite(double capacite){
        this.capacite= capacite;
    }
     public void test(){
        getContenu();
        System.out.println("TEST");
    }

}
