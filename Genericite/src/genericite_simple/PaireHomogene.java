package genericite_simple;

public class PaireHomogene <T> extends Paire<T,T>{

    public PaireHomogene(T firstsecd){
        super(firstsecd, firstsecd);
    }

    public static void main(String [] arg){
        PaireHomogene<String> pairehomo= new PaireHomogene<>("fr");
    }
}
