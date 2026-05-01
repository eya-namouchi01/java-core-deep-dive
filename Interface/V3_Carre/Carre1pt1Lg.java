package seance1_interfaces_solution.V3_Carre;


import java.util.Scanner;

public class Carre1pt1Lg extends RectangleABS implements Carre{

    private int cote;


    public void setCote(int cote) {
        this.cote = cote;
    }

    public Carre1pt1Lg(){}
    public Carre1pt1Lg(Point2d point, int cote){
        super.setPointHG(point);
        setCote(cote);

    }


    public int cote(){
        return  cote;
    }
    public void saisie(Scanner clavier){
        super.saisie(clavier);
        System.out.println("Coté ?");
        cote=clavier.nextInt();
    };
    public String toString() {
        return "carré, d'aire "+this.aire();
    }


}
