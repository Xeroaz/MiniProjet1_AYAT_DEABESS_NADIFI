public class Reservation {

    // Identifiant unique de la réservation
    private int numeroReservation;

    // Date à laquelle la réservation a été faite
    private String dateReservation;

    // Statut de la réservation : En attente, Confirmé, Annulé...
    private String statut;

    // Vol concerné par la réservation
    private Vol vol;

    // Passager qui a effectué la réservation
    private Passager passager;

    // Constructeur par défaut
    public Reservation() {
        this.numeroReservation = 0;
        this.dateReservation = "";
        this.statut = "";
        this.vol = null;
        this.passager = null;
    }

    // Constructeur avec paramètres
    public Reservation(int numeroReservation, String dateReservation, String statut, Vol vol, Passager passager) {
        this.numeroReservation = numeroReservation;
        this.dateReservation = dateReservation;
        this.statut = statut;
        this.vol = vol;
        this.passager = passager;
    }

    // Getters : permettent de récupérer les valeurs des attributs privés
    public int getNumeroReservation() {
        return numeroReservation;
    }

    public String getDateReservation() {
        return dateReservation;
    }

    public String getStatut() {
        return statut;
    }

    public Vol getVol() {
        return vol;
    }

    public Passager getPassager() {
        return passager;
    }

    // Setters : permettent de modifier les valeurs des attributs privés
    public void setNumeroReservation(int numeroReservation) {
        this.numeroReservation = numeroReservation;
    }

    public void setDateReservation(String dateReservation) {
        this.dateReservation = dateReservation;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void setVol(Vol vol) {
        this.vol = vol;
    }

    public void setPassager(Passager passager) {
        this.passager = passager;
    }

    // Confirme la réservation
    public void confirmerReservation() {
        this.statut = "Confirmé";
        System.out.println("La réservation N° " + numeroReservation + " a été confirmée.");
    }

    // Annule la réservation
    public void annulerReservation() {
        this.statut = "Annulé";
        System.out.println("La réservation N° " + numeroReservation + " a été annulée.");
    }

    // Modifie les informations principales d'une réservation
    public void modifierReservation(String dateReservation, String statut, Vol vol) {
        this.dateReservation = dateReservation;
        this.statut = statut;
        this.vol = vol;

        System.out.println("La réservation N° " + numeroReservation + " a bien été modifiée.");
    }

    // Retourne les informations de la réservation sous forme de texte
    @Override
    public String toString() {
        return "Réservation N° : " + numeroReservation +
                "\nDate de réservation : " + dateReservation +
                "\nStatut : " + statut +
                "\nVol : " + (vol != null ? vol.getNumeroVol() : "Aucun") +
                "\nPassager : " + (passager != null ? passager.getNom() : "Aucun");
    }
}