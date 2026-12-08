public class TestParcours {
    public static void main(String[] args) {
        Parcours p1 = new Parcours(
            "Visite historique", "Monastir", 120
        );
        Parcours p2 = new Parcours(
            "Tour de la ville", "Sousse", 90
        );
        ParcoursGuide p3 = new ParcoursGuide(
            "Decouverte de Mahdia", "Mahdia", 100, "Sami"
        );
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        p1.setDuree(150);
        System.out.println("Apres modification :");
        System.out.println(p1);
    }
}
