package genericite_simple;

import java.util.ArrayList;

public class FileAttente <T>{
    private String nomFile;
    private static int nbEntreesTotal = 0;
    private ArrayList<T> contenu;


    public FileAttente(){
        contenu=new ArrayList<T>();}

    public void entre(T p){
        contenu.add(p);
        nbEntreesTotal++;
    }

    public T sort()
    {
        T p=null;
        if (!contenu.isEmpty())
        {p=contenu.get(0);
            contenu.remove(0);}
        return p;
    }

    public int nbElements(){
        return contenu.size();
    }

    public boolean estVide(){
        return contenu.isEmpty();
    }

    private String descriptionContenu()
    {
        String resultat = "";
        for (T p:this.contenu)
            resultat += p + " ";
        return resultat;
    }

    public String toString(){
        return ""+descriptionContenu();
    }

public static int nbElement(){
        return nbEntreesTotal;
}

    public static <K>boolean equals(FileAttente<K>fileAttente1, FileAttente<K> fileAttente2){
        while (true){
        for (K element: fileAttente1.contenu){
            if (!fileAttente2.contenu.contains(element))
                return false;
    }
            return true;
        }
}
    public boolean memeContenu(FileAttente<T>fileAttente){
        return this.contenu
                .equals(fileAttente.contenu);
    }

    public <C> boolean  memeLongueur(FileAttente<C>fileAttente){
        return fileAttente.contenu.size()== contenu.size();
    }

















    }
