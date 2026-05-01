package seance1_interfaces_solution.V2_RectangleABS;

import java.util.Scanner;

public abstract class RectangleABS implements IRectangle{
    private Point2d pointHG = new Point2d();

    public RectangleABS(){}

    public Point2d getPointHG() {
        return this.pointHG;
    }

    public void setPointHG(Point2d pointHG) {
        this.pointHG = pointHG;
    }

    public void saisie(Scanner clavier) {
        System.out.println("Point haut gauche ?");
        pointHG.saisie(clavier);
    }

    public String toString() {
        return "rectangle, d'aire "+this.aire();
    }

}
