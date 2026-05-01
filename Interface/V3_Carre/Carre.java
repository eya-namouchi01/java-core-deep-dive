package seance1_interfaces_solution.V3_Carre;

public interface Carre extends IRectangle{
    int cote();

    default public int aire(){
        return cote() * cote();
    };
}
