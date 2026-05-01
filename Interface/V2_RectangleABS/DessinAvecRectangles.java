package seance1_interfaces_solution.V2_RectangleABS;

import java.util.ArrayList;

public class DessinAvecRectangles {
	
	// attributs
	
	//private ArrayList<Rectangle1pt2lg> listeRectangles = new ArrayList<>();
    //SOLUTION1
    //private ArrayList<Rectangle2pts> listeRectangles2pts = new ArrayList<>();

    //SOLUTION2
    private ArrayList<IRectangle> listeRectangles = new ArrayList<>();



    // constructeurs
	
	public DessinAvecRectangles() {}
	
	// méthodes
	
	public void ajoute(Rectangle1pt2lg r) {
		if (! listeRectangles.contains(r))
			listeRectangles.add(r);
	}
	
	public double aireMoyenne() {
		int sommeAires=0;
		for (IRectangle r : listeRectangles)
			sommeAires+=r.aire();
		if (listeRectangles.isEmpty())
		{
			return 0;
		}
		else 
		{
			return sommeAires/listeRectangles.size();
		}
	}

}
