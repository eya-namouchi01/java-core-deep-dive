package genericite_simple;

import java.util.Date;

public class EntreeAgenda extends Paire<Date, String>{
    public EntreeAgenda(Date f, String s ){
        super(f,s);
    }

    public static void main(String [] arg){
        EntreeAgenda pairehomo= new EntreeAgenda(new Date(), "Partiel Structure de données");
    }
}
