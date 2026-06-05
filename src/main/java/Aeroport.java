import java.util.ArrayList;

public class Aeroport {

    private String nom;          // Nom de l'aéroport
    private String ville;        // Ville où se trouve l'aéroport
    private String description;  // Description de l'aéroport
    private ArrayList<Vol> vols; // Liste des vols associés à cet aéroport

    // Constructeur vide
    public Aeroport() {
        this.nom = "";
        this.ville = "";
        this.description = "";
        this.vols = new ArrayList<>();
    }

    // Constructeur avec paramètres
    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
        this.vols = new ArrayList<>();
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<Vol> getVols() {
        return vols;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setVols(ArrayList<Vol> vols) { // Cree la liste s'il n'y a pas de vols
        if (vols != null) {
            this.vols = vols;
        } else {
            this.vols = new ArrayList<>();
        }
    }

    // Affecte un vol à l'aéroport
    public void affecterVol(Vol vol) {
        if (vol == null) { // Empêche l'ajout de vol non conforme
            System.out.println("Impossible d'affecter un vol invalide à l'aéroport.");
            return;
        }

        vols.add(vol);
        System.out.println("Le vol " + vol.getNumeroVol() + " a été ajouté à l'aéroport " + nom + ".");
    }

    // Affiche tous les vols associés à l'aéroport
    public void afficherVols() {
        System.out.println("--- Vols de l'aéroport " + nom + " ---");

        if (vols.isEmpty()) {
            System.out.println("Aucun vol associé à cet aéroport.");
            return;
        }

        for (Vol vol : vols) { // Boucle simplifiée pour faire le tour des vols
            System.out.println(vol.getNumeroVol() + " : " + vol.getOrigine() + " -> " + vol.getDestination());
        }
    }

    // Retourne les infos de l'aéroport sous forme de texte
    @Override
    public String toString() {
        return "Nom : " + nom + "\nVille : " + ville + "\nDescription : " + description + "\nNombre de vols associés : " + vols.size();
    }
}