package seance1_interfaces_solution.V3_Carre;


import java.util.Scanner;

public class MainRectangles {

	public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        Point2d p1 = new Point2d(1,2);
		Point2d p2 = new Point2d(3,3);
		Point2d p3 = new Point2d(4,5);

		Rectangle1pt2lg r1 = new Rectangle1pt2lg(p1, 2, 3);
		Rectangle1pt2lg r2 = new Rectangle1pt2lg(p2, 3, 4);
		
		Rectangle2pts r3 = new Rectangle2pts(p1,p2);
		Rectangle2pts r4 = new Rectangle2pts(p1,p3);	
			
		DessinAvecRectangles dessin1 = new DessinAvecRectangles();
		dessin1.ajoute(r1);
		dessin1.ajoute(r2);
        dessin1.ajoute(r3);
        dessin1.ajoute(r4);
        System.out.println("aire moyenne "+dessin1.aireMoyenne());

        r1.saisie(sc);
        r3.saisie(sc);
        System.out.println("aire moyenne "+dessin1.aireMoyenne());



        Point2d p = new Point2d(1,1);

        Carre1pt1Lg c1 = new Carre1pt1Lg(p,4);
        System.out.println("carre: "+c1);
        c1.saisie(sc);
        System.out.println(c1);

        Carre1pt1Lg c2 = new Carre1pt1Lg();
        c2.saisie(sc);
        System.out.println(c2);

        System.out.println("aire moyenne "+dessin1.aireMoyenne());

    }


}
