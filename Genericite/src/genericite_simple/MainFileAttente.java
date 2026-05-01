//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package genericite_simple;

public class MainFileAttente {
    public static void main(String[] args) {

        Personne p1= new Personne("Victor");
        Personne p2= new Personne("Mehdi");

        FileAttente<Personne> filePersonne= new FileAttente<>();
        filePersonne.entre(p1);
        filePersonne.entre(p2);

        Tache t1= new Tache("1","Mettre installation sous tension");
        Tache t2 = new Tache("2","Démarrage ordinateurs");
        Tache t3= new Tache("3","Lancer les jobs");

        FileAttente<Tache> filetache1= new FileAttente<>();
        filetache1.entre(t1);
        filetache1.entre(t2);
        filetache1.entre(t3);

        FileAttente<Tache> filetache2= new FileAttente<>();
        filetache2.entre(t2);
        filetache2.entre(t1);
        filetache2.entre(t3);


        System.out.println(filetache1.memeLongueur(filePersonne));
        System.out.println(filetache1.memeContenu(filetache1));
        System.out.println(FileAttente.equals(filetache1,filetache2));


    }
}