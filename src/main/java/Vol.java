import java.util.ArrayList;

public class Vol {

    // Informations principales du vol
    private String numeroVol;
    private String origine;
    private String destination;
    private String dateHeureDepart;
    private String dateHeureArrivee;
    private String etat;

    // Avion et aéroports associés au vol
    private Avion avion;
    private Aeroport aeroportDepart;
    private Aeroport aeroportArrivee;

    // Équipage affecté au vol
    private Pilote pilote;
    private PersonnelCabine personnelCabine;

    // Liste des réservations liées à ce vol
    private ArrayList<Reservation> reservations;

    // Constructeur par défaut
    public Vol() {
        this.numeroVol = "";
        this.origine = "";
        this.destination = "";
        this.dateHeureDepart = "";
        this.dateHeureArrivee = "";
        this.etat = "";
        this.avion = null;
        this.aeroportDepart = null;
        this.aeroportArrivee = null;
        this.pilote = null;
        this.personnelCabine = null;
        this.reservations = new ArrayList<>();
    }

    // Constructeur avec paramètres
    public Vol(String numeroVol, String origine, String destination,
               String dateHeureDepart, String dateHeureArrivee, String etat,
               Avion avion, Aeroport aeroportArrivee, Aeroport aeroportDepart,
               ArrayList<Reservation> reservations) {

        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = etat;
        this.avion = avion;
        this.aeroportDepart = aeroportDepart;
        this.aeroportArrivee = aeroportArrivee;
        this.pilote = null;
        this.personnelCabine = null;

        // Si une liste est donnée, on l'utilise. Sinon, on crée une liste vide.
        if (reservations != null) {
            this.reservations = reservations;
        } else {
            this.reservations = new ArrayList<>();
        }
    }

    // Getters : permettent de récupérer les valeurs des attributs privés
    public String getNumeroVol() {
        return numeroVol;
    }

    public String getOrigine() {
        return origine;
    }

    public String getDestination() {
        return destination;
    }

    public String getDateHeureDepart() {
        return dateHeureDepart;
    }

    public String getDateHeureArrivee() {
        return dateHeureArrivee;
    }

    public String getEtat() {
        return etat;
    }

    public Avion getAvion() {
        return avion;
    }

    public Aeroport getAeroportDepart() {
        return aeroportDepart;
    }

    public Aeroport getAeroportArrivee() {
        return aeroportArrivee;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public PersonnelCabine getPersonnelCabine() {
        return personnelCabine;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    // Setters : permettent de modifier les valeurs des attributs privés
    public void setNumeroVol(String numeroVol) {
        this.numeroVol = numeroVol;
    }

    public void setOrigine(String origine) {
        this.origine = origine;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDateHeureDepart(String dateHeureDepart) {
        this.dateHeureDepart = dateHeureDepart;
    }

    public void setDateHeureArrivee(String dateHeureArrivee) {
        this.dateHeureArrivee = dateHeureArrivee;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    public void setAeroportDepart(Aeroport aeroportDepart) {
        this.aeroportDepart = aeroportDepart;
    }

    public void setAeroportArrivee(Aeroport aeroportArrivee) {
        this.aeroportArrivee = aeroportArrivee;
    }

    public void setPilote(Pilote pilote) {
        this.pilote = pilote;
    }

    public void setPersonnelCabine(PersonnelCabine personnelCabine) {
        this.personnelCabine = personnelCabine;
    }

    public void setReservations(ArrayList<Reservation> reservations) {
        if (reservations != null) {
            this.reservations = reservations;
        } else {
            this.reservations = new ArrayList<>();
        }
    }

    // Ajoute ce vol dans une liste de planning
    public void planifierVol(ArrayList<Vol> planning) {
        if (planning != null) {
            planning.add(this);
            System.out.println("Le vol " + numeroVol + " a été ajouté au planning.");
        } else {
            System.out.println("Impossible de planifier le vol : planning invalide.");
        }
    }

    // Annule le vol en changeant son état
    public void annulerVol() {
        this.etat = "Annulé";
        System.out.println("Le vol " + numeroVol + " a été annulé.");
    }

    // Modifie les informations principales du vol
    public void modifierVol(String origine, String destination,
                            String dateHeureDepart, String dateHeureArrivee,
                            String etat) {

        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = etat;

        System.out.println("Le vol " + numeroVol + " a bien été modifié.");
    }

    // Affecte un équipage au vol
    public void affecterEquipage(Pilote pilote, PersonnelCabine personnelCabine) {
        this.pilote = pilote;
        this.personnelCabine = personnelCabine;

        if (pilote != null) {
            pilote.affecterVol(this);
        }

        if (personnelCabine != null) {
            personnelCabine.affecterVol(this);
        }

        System.out.println("L'équipage a été affecté au vol " + numeroVol + ".");
    }

    // Ajoute une réservation au vol
    public void ajouterReservation(Reservation reservation) {
        if (reservation != null) {
            reservations.add(reservation);
        }
    }

    // Supprime une réservation du vol à partir de son numéro
    public void supprimerReservation(int numeroReservation) {
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getNumeroReservation() == numeroReservation) {
                reservations.remove(i);
                System.out.println("La réservation N° " + numeroReservation + " a été supprimée du vol.");
                return;
            }
        }

        System.out.println("Aucune réservation trouvée pour le numéro : " + numeroReservation);
    }

    // Affiche la liste des passagers du vol
    public void listerPassagers() {
        System.out.println("--- Liste des passagers du vol " + numeroVol + " ---");

        if (reservations.isEmpty()) {
            System.out.println("Aucun passager pour ce vol.");
            return;
        }

        for (Reservation reservation : reservations) {
            if (reservation.getPassager() != null) {
                System.out.println(reservation.getPassager().getNom());
            }
        }
    }

    // Ancien nom gardé pour compatibilité avec ton ancien code
    public void listingPassenger() {
        listerPassagers();
    }

    // Retourne les informations du vol sous forme de texte
    @Override
    public String toString() {
        return "Numéro de vol : " + numeroVol +
                "\nOrigine : " + origine +
                "\nDestination : " + destination +
                "\nHeure de départ : " + dateHeureDepart +
                "\nHeure d'arrivée : " + dateHeureArrivee +
                "\nÉtat : " + etat +
                "\nAvion : " + (avion != null ? avion.getImmatriculation() : "Aucun") +
                "\nAéroport de départ : " + (aeroportDepart != null ? aeroportDepart.getNom() : "Aucun") +
                "\nAéroport d'arrivée : " + (aeroportArrivee != null ? aeroportArrivee.getNom() : "Aucun") +
                "\nPilote : " + (pilote != null ? pilote.getNom() : "Aucun") +
                "\nPersonnel cabine : " + (personnelCabine != null ? personnelCabine.getNom() : "Aucun") +
                "\nNombre de réservations : " + reservations.size();
    }
}