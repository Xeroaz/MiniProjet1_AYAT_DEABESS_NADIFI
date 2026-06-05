public class Avion {

    private String immatriculation;   // Identifiant de l'avion
    private String modele;            // Modèle de l'avion
    private int capacite;             // Nombre max de passagers
    private Vol monVol;               // Vol affecté à l'avion

    // Constructeur vide
    public Avion() {
        this.immatriculation = "";
        this.modele = "";
        this.capacite = 0;
        this.monVol = null;
    }

    // Constructeur avec paramètres
    public Avion(String immatriculation, String modele, int capacite, Vol monVol) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
        this.monVol = monVol;
    }

    // Getters
    public String getImmatriculation() {
        return immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public Vol getMonVol() {
        return monVol;
    }

    // Setters
    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public void setMonVol(Vol monVol) {
        this.monVol = monVol;
    }

    // Vérifie si l'avion est disponible
    public boolean verifierDisponibilite() {
        return monVol == null;
    }

    // Affecte un vol à l'avion seulement s'il est disponible
    public void affecterVol(Vol vol) {
        if (vol == null) {
            System.out.println("Impossible d'affecter un vol invalide.");
            return;
        }

        if (verifierDisponibilite()) {
            this.monVol = vol;
            vol.setAvion(this);

            System.out.println("Le vol " + vol.getNumeroVol() + " a bien été affecté à l'avion " + immatriculation + ".");
        } else {
            System.out.println("L'avion " + immatriculation + " n'est pas disponible. Il est déjà affecté au vol " + monVol.getNumeroVol() + ".");
        }
    }

    // Libère l'avion en supprimant son vol affecté
    public void libererAvion() {
        if (monVol == null) {
            System.out.println("L'avion est déjà disponible.");
        } else {
            System.out.println("L'avion " + immatriculation + " a été libéré du vol " + monVol.getNumeroVol() + ".");
            this.monVol = null;
        }
    }

    // Retourne les informations de l'avion sous forme de texte
    @Override
    public String toString() {
        return "Immatriculation : " + immatriculation + "\nModèle : " + modele + "\nCapacité : " + capacite + "\nVol affecté : " + (monVol != null ? monVol.getNumeroVol() : "Aucun");
    }
}