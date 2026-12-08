
import java.util.ArrayList;
class Equipement {
    private int id;
    private String marque;
    private boolean disponible;
    public Equipement(int id, String marque) {
        this.id = id;
        this.marque = marque;
        this.disponible = true;
    }
    public int getId() {
        return id;
    }
    public String getMarque() {
        return marque;
    }
    public boolean isDisponible() {
        return disponible;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    public void afficherInformations() {
        System.out.println("ID : " + id);
        System.out.println("Marque : " + marque);
        System.out.println("Disponible : " + disponible);
    }
}
class Camion extends Equipement {
    private double capacite;

    public Camion(int id, String marque, double capacite) {
        super(id, marque);
        this.capacite = capacite;
    }
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Capacite : " + capacite + " tonnes");
    }
}
class CamionGrue extends Camion {
    private double puissanceGrue;
    public CamionGrue(int id, String marque,
                      double capacite, double puissanceGrue) {
        super(id, marque, capacite);
        this.puissanceGrue = puissanceGrue;
    }
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Puissance grue : " + puissanceGrue);
    }
}
class Velo extends Equipement {
    private String typeVelo;
    public Velo(int id, String marque, String typeVelo) {
        super(id, marque);
        this.typeVelo = typeVelo;
    }
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Type velo : " + typeVelo);
    }
}
class Trottinette extends Equipement {
    private double autonomie;

    public Trottinette(int id, String marque, double autonomie) {
        super(id, marque);
        this.autonomie = autonomie;
    }
    @Override
    public void afficherInformations() {
        super.afficherInformations();
        System.out.println("Autonomie : " + autonomie + " km");
    }
}
class Client {
    private int idClient;
    private String nom;
    private String telephone;
    public Client(int idClient, String nom, String telephone) {
        this.idClient = idClient;
        this.nom = nom;
        this.telephone = telephone;
    }
    public String getNom() {
        return nom;
    }
    public void afficherClient() {
        System.out.println("ID client : " + idClient);
        System.out.println("Nom : " + nom);
        System.out.println("Telephone : " + telephone);
    }
}
class Location {
    private Client client;
    private Equipement equipement;
    private double prix;
    public Location(Client client, Equipement equipement, double prix) {
        this.client = client;
        this.equipement = equipement;
        this.prix = prix;
    }
    public Equipement getEquipement() {
        return equipement;
    }
    public void afficherLocation() {
        System.out.println("Client : " + client.getNom());
        System.out.println("Equipement ID : " + equipement.getId());
        System.out.println("Prix : " + prix);
    }
}
class Agence {
    private ArrayList<Equipement> parc;
    private final ArrayList<Location> locations;

    public Agence() {
        parc = new ArrayList<>();
        locations = new ArrayList<>();
    }

    public Agence(ArrayList<Location> locations) {
        this.locations = locations;
    }
    public void ajouterEquipement(Equipement e) {
        parc.add(e);
        System.out.println("Equipement ajoute avec succes !");
    }
    public void afficherParc() {
        for (Equipement e : parc) {
            e.afficherInformations();
            System.out.println("-------------------");
        }
    }
    public void afficherDisponibles() {
        for (Equipement e : parc) {
            if (e.isDisponible()) {
                e.afficherInformations();
                System.out.println("-------------------");
            }
        }
    }
    public Equipement rechercherEquipement(int id) {
        for (Equipement e : parc) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }
    public void modifierEquipement(int id, String nouvelleMarque) {
        Equipement e = rechercherEquipement(id);

        if (e != null) {
            e.setMarque(nouvelleMarque);
            System.out.println("Modification effectuee !");
        } else {
            System.out.println("Equipement introuvable !");
        }
    }
    public void supprimerEquipement(int id) {
        Equipement e = rechercherEquipement(id);
        if (e != null && e.isDisponible()) {
            parc.remove(e);
            System.out.println("Equipement supprime !");
        } else {
            System.out.println("Equipement introuvable ou deja loue !");
        }
    }
    public void louerEquipement(int id, Client client, double prix) {
        Equipement e = rechercherEquipement(id);
        if (e != null && e.isDisponible()) {
            e.setDisponible(false);
            Location location = new Location(client, e, prix);
            locations.add(location);
            System.out.println("Location enregistree !");
        } else {
            System.out.println("Equipement non disponible !");
        }
    }
    public void retournerEquipement(int id) {
        for (Location l : locations) {
            Equipement e = l.getEquipement();
            if (e.getId() == id && !e.isDisponible()) {
                e.setDisponible(true);
                locations.remove(l);
                System.out.println("Retour effectue avec succes !");
                return;
            }
        }

        System.out.println("Aucune location trouvee !");
    }

    public ArrayList<Equipement> getParc() {
        return parc;
    }

    public void setParc(ArrayList<Equipement> parc) {
        this.parc = parc;
    }
}
public class Partie3 {
    public static void main(String[] args) {
        Agence agence = new Agence();
        Camion c1 = new Camion(1, "Mercedes", 10);
        CamionGrue cg1 = new CamionGrue(2, "Volvo", 15, 20);
        Velo v1 = new Velo(3, "BTWIN", "VTT");
        Trottinette t1 = new Trottinette(4, "Xiaomi", 40);
        agence.ajouterEquipement(c1);
        agence.ajouterEquipement(cg1);
        agence.ajouterEquipement(v1);
        agence.ajouterEquipement(t1);
        System.out.println("\n===== PARC COMPLET =====");
        agence.afficherParc();
        System.out.println("\n===== EQUIPEMENTS DISPONIBLES =====");
        agence.afficherDisponibles();
        System.out.println("\n===== RECHERCHE =====");
        Equipement resultat = agence.rechercherEquipement(3);
        if (resultat != null) {
            resultat.afficherInformations();
        } else {
            System.out.println("Equipement introuvable !");
        }
        System.out.println("\n===== MODIFICATION =====");
        agence.modifierEquipement(3, "Decathlon");
        Client client1 = new Client(1, "Ahmed", "22111222");
        System.out.println("\n===== LOCATION =====");
        agence.louerEquipement(3, client1, 25);
        System.out.println("\n===== DISPONIBILITES APRES LOCATION =====");
        agence.afficherDisponibles();
        System.out.println("\n===== RETOUR =====");
        agence.retournerEquipement(3);
        System.out.println("\n===== SUPPRESSION =====");
        agence.supprimerEquipement(4);
        System.out.println("\n===== PARC FINAL =====");
        agence.afficherParc();
    }
}
