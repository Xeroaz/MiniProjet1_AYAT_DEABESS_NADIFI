import java.util.ArrayList;

public class Passager extends Personne {

    // Attribut spécifique au passager
    private String passeport;

    // Liste des réservations effectuées par le passager
    private ArrayList<Reservation> reservations;

    // Constructeur par défaut
    public Passager() {
        super(); // Appelle le constructeur par défaut de Personne
        this.passeport = "";
        this.reservations = new ArrayList<>();
    }

    // Constructeur avec paramètres
    public Passager(String passeport, String identifiant, String nom, String adresse, String contact) {
        // Appelle le constructeur de la classe mère Personne
        super(identifiant, nom, adresse, contact);

        this.passeport = passeport;
        this.reservations = new ArrayList<>();
    }

    // Getter : récupère le numéro de passeport
    public String getPasseport() {
        return passeport;
    }

    // Getter : récupère la liste des réservations du passager
    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    // Setter : modifie le numéro de passeport
    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }

    // Réserve un vol pour le passager
    public void reserverVol(int numeroReservation, String dateReservation, String statut, Vol vol) {
        // Création d'une nouvelle réservation liée au passager actuel et au vol choisi
        Reservation reservation = new Reservation(numeroReservation, dateReservation, statut, vol, this);

        // Ajout de la réservation dans la liste du passager
        reservations.add(reservation);

        // Ajout aussi dans la liste des réservations du vol
        // Cela permet au vol de connaître ses passagers/réservations
        if (vol != null) {
            vol.getReservations().add(reservation);
        }

        System.out.println("Réservation créée pour le passager " + getNom()
                + " sur le vol " + vol.getNumeroVol() + ".");
    }

    // Annule une réservation à partir de son numéro
    public void annulerReservation(int numeroReservation) {
        for (int i = 0; i < reservations.size(); i++) {
            Reservation reservation = reservations.get(i);

            if (reservation.getNumeroReservation() == numeroReservation) {
                // On annule d'abord le statut de la réservation
                reservation.annulerReservation();

                // On la retire aussi de la liste des réservations du vol
                if (reservation.getVol() != null) {
                    reservation.getVol().getReservations().remove(reservation);
                }

                // On la retire de la liste du passager
                reservations.remove(i);

                System.out.println("La réservation N° " + numeroReservation + " a été supprimée de la liste du passager.");
                return;
            }
        }

        System.out.println("Aucune réservation trouvée avec le numéro : " + numeroReservation);
    }

    // Affiche une réservation précise du passager
    public void obtenirReservation(int numeroReservation) {
        for (Reservation reservation : reservations) {
            if (reservation.getNumeroReservation() == numeroReservation) {
                System.out.println(reservation);
                return;
            }
        }

        System.out.println("Aucune réservation trouvée avec le numéro : " + numeroReservation);
    }

    // Retourne les informations complètes du passager
    @Override
    public String toString() {
        return super.toString() +
                "\nPasseport N° : " + passeport +
                "\nNombre de réservations : " + reservations.size();
    }
}
