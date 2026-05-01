package genericite_simple;

public class BouteilleEtiquetee<T>extends Bouteille{
    private T typeEtiquette;

    public BouteilleEtiquetee(String contenu, T type){
        super(contenu);
        this.typeEtiquette= type;
    }

    public static void main (String[] a)
    {
        BouteilleEtiquetee<Etiquette> b1 = new BouteilleEtiquetee<>(
                "Sirop",
                new Etiquette(0,"LaPetiteFerme","chemin des Alpes",
                        "sirop de fraise",1));


        BouteilleEtiquetee<String> b2 = new BouteilleEtiquetee<String>("Sirop","sirop de fraise");
    }

}
