
public class Parcours {

    private final String intitule;
    private final String villeDepart;
    private int duree;

    // Constructeur
    public Parcours(String intitule, String villeDepart, int duree) {
        this.intitule = intitule;
        this.villeDepart = villeDepart;
        this.duree = duree;
    }

    // Getters
    public String getIntitule() {
        return intitule;
    }

    public String getVilleDepart() {
        return villeDepart;
    }

    public int getDuree() {
        return duree;
    }

    // Setter
    public void setDuree(int duree) {
        this.duree = duree;
    }

    // toString
    @Override
    public String toString() {
        return "Intitule : " + intitule
             + ", Ville : " + villeDepart
             + ", Duree : " + duree + " minutes";
    }
}
