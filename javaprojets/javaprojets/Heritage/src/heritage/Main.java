package heritage;
public class Main {
    public static void main(String[] args) {
        // ObjetPostal o1 = new ObjetPostal("Paris", "Lyon", 1.2, 0.5, Taux.faible);
        // ObjetPostal o2 = new ObjetPostal("Marseille", "Toulouse", 2.8, 1.1, Taux.moyen);
        // ObjetPostal o3 = new ObjetPostal("Nice", "Bordeaux", 0.9, 0.3, Taux.fort);

        Lettre lettre1 = new Lettre("Nice", "kouk", "6120", 0.9, 0.3, Taux.fort, false);
        Lettre lettre2 = new Lettre("Nice", "Sbou", "34070", 0.9, 3, Taux.fort, true);

        Colis colis1 = new Colis("Nice", "Miko", "34075", 0.9, 3, Taux.fort,
                "declaration", 22);

        Colis colis2 = new Colis("Nice", "Frodok", "34570", 0.9, 3, Taux.fort,
                "declaration", 22);
        SacPostal sac = new SacPostal(22);
        sac.ajouter(lettre1);
        sac.creer("37040");
        System.out.println(sac.getContenu());
        sac.test();
    }
}
