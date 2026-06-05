import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Statistiques {

    // Liste des vols du système
    private ArrayList<Vol> vols;

    // Liste des passagers du système
    private ArrayList<Passager> passagers;

    // Constructeur avec paramètres
    public Statistiques(ArrayList<Vol> vols, ArrayList<Passager> passagers) {
        this.vols = vols;
        this.passagers = passagers;
    }

    // Getter : récupère la liste des vols
    public ArrayList<Vol> getVols() {
        return vols;
    }

    // Getter : récupère la liste des passagers
    public ArrayList<Passager> getPassagers() {
        return passagers;
    }

    // Setter : modifie la liste des vols
    public void setVols(ArrayList<Vol> vols) {
        this.vols = vols;
    }

    // Setter : modifie la liste des passagers
    public void setPassagers(ArrayList<Passager> passagers) {
        this.passagers = passagers;
    }

    // Calcule le nombre total de réservations
    public int calculerNombreReservations() {
        int total = 0;

        for (Passager passager : passagers) {
            total += passager.getReservations().size();
        }

        return total;
    }

    // Trouve la destination la plus populaire
    public String trouverDestinationPopulaire() {
        if (vols == null || vols.isEmpty()) {
            return "Aucune destination";
        }

        HashMap<String, Integer> compteurDestinations = new HashMap<>();

        // On compte le nombre de fois où chaque destination apparaît
        for (Vol vol : vols) {
            String destination = vol.getDestination();

            compteurDestinations.put(
                    destination,
                    compteurDestinations.getOrDefault(destination, 0) + 1
            );
        }

        String destinationPopulaire = "";
        int max = 0;

        // On cherche la destination avec le plus grand nombre d'apparitions
        for (Map.Entry<String, Integer> entree : compteurDestinations.entrySet()) {
            if (entree.getValue() > max) {
                max = entree.getValue();
                destinationPopulaire = entree.getKey();
            }
        }

        return destinationPopulaire;
    }

    // Génère un rapport simple sur l'activité
    public void genererRapport() {
        System.out.println("\n=== Rapport Statistique ===");

        if (vols == null) {
            System.out.println("Nombre de vols : 0");
        } else {
            System.out.println("Nombre de vols : " + vols.size());
        }

        if (passagers == null) {
            System.out.println("Nombre de passagers : 0");
        } else {
            System.out.println("Nombre de passagers : " + passagers.size());
        }

        System.out.println("Nombre de réservations : " + calculerNombreReservations());
        System.out.println("Destination la plus populaire : " + trouverDestinationPopulaire());

        System.out.println("===========================\n");
    }
}