import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Scanner utilisé pour lire les choix et les saisies de l'utilisateur
        Scanner sc = new Scanner(System.in);

        // Listes principales du programme
        ArrayList<Passager> passagers = new ArrayList<>();
        ArrayList<Vol> vols = new ArrayList<>();
        ArrayList<Avion> avions = new ArrayList<>();
        ArrayList<Aeroport> aeroports = new ArrayList<>();

        // Importation des vols depuis un fichier CSV
        // Cette méthode sera dans la classe GestionFichiers
        GestionFichiers.importerVols("vols.csv", vols);

        System.out.println("Vols chargés : " + vols.size());

        int choix = 0;

        // Boucle principale du menu
        while (choix != 7) {

            System.out.println("\n=== Système de Réservation Aérienne ===");
            System.out.println("1. Créer un passager");
            System.out.println("2. Créer un aéroport");
            System.out.println("3. Créer un avion");
            System.out.println("4. Créer un vol");
            System.out.println("5. Réserver un vol");
            System.out.println("6. Afficher le rapport");
            System.out.println("7. Quitter");
            System.out.print("Votre choix : ");

            choix = sc.nextInt();
            sc.nextLine(); // Vide le buffer après nextInt()

            switch (choix) {

                case 1:
                    // Création d'un passager
                    System.out.print("Identifiant : ");
                    String id = sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Adresse : ");
                    String adresse = sc.nextLine();

                    System.out.print("Contact : ");
                    String contact = sc.nextLine();

                    System.out.print("Numéro de passeport : ");
                    String passeport = sc.nextLine();

                    Passager passager = new Passager(passeport, id, nom, adresse, contact);
                    passagers.add(passager);

                    System.out.println("Passager " + nom + " créé.");
                    break;

                case 2:
                    // Création d'un aéroport
                    System.out.print("Nom de l'aéroport : ");
                    String nomAeroport = sc.nextLine();

                    System.out.print("Ville : ");
                    String ville = sc.nextLine();

                    System.out.print("Description : ");
                    String description = sc.nextLine();

                    Aeroport aeroport = new Aeroport(nomAeroport, ville, description);
                    aeroports.add(aeroport);

                    System.out.println("Aéroport " + nomAeroport + " créé.");
                    break;

                case 3:
                    // Création d'un avion
                    System.out.print("Immatriculation : ");
                    String immatriculation = sc.nextLine();

                    System.out.print("Modèle : ");
                    String modele = sc.nextLine();

                    System.out.print("Capacité : ");
                    int capacite = sc.nextInt();
                    sc.nextLine();

                    Avion avion = new Avion(immatriculation, modele, capacite, null);
                    avions.add(avion);

                    System.out.println("Avion " + modele + " créé.");
                    break;

                case 4:
                    // Création d'un vol
                    // Il faut au moins un avion et deux aéroports pour créer un vol
                    if (avions.isEmpty() || aeroports.size() < 2) {
                        System.out.println("Créez d'abord au moins 1 avion et 2 aéroports.");
                        break;
                    }

                    System.out.print("Numéro de vol : ");
                    String numeroVol = sc.nextLine();

                    System.out.print("Origine : ");
                    String origine = sc.nextLine();

                    System.out.print("Destination : ");
                    String destination = sc.nextLine();

                    System.out.print("Date/heure de départ : ");
                    String depart = sc.nextLine();

                    System.out.print("Date/heure d'arrivée : ");
                    String arrivee = sc.nextLine();

                    Vol vol = new Vol(
                            numeroVol,
                            origine,
                            destination,
                            depart,
                            arrivee,
                            "Prévu",
                            avions.get(0),
                            aeroports.get(1),
                            aeroports.get(0),
                            new ArrayList<>()
                    );

                    vols.add(vol);

                    // Affectation du vol au premier avion disponible de la liste
                    avions.get(0).affecterVol(vol);

                    // Association du vol aux aéroports
                    aeroports.get(0).affecterVol(vol);
                    aeroports.get(1).affecterVol(vol);

                    // Sauvegarde des vols dans un fichier CSV
                    GestionFichiers.exporterVols("vols.csv", vols);

                    System.out.println("Vol " + numeroVol + " créé et sauvegardé.");
                    break;

                case 5:
                    // Réservation d'un vol
                    // Il faut au moins un passager et un vol
                    if (passagers.isEmpty() || vols.isEmpty()) {
                        System.out.println("Créez d'abord un passager et un vol.");
                        break;
                    }

                    System.out.print("Numéro de réservation : ");
                    int numeroReservation = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Date de réservation : ");
                    String dateReservation = sc.nextLine();

                    // Pour simplifier, on réserve le premier vol pour le premier passager
                    passagers.get(0).reserverVol(
                            numeroReservation,
                            dateReservation,
                            "En attente",
                            vols.get(0)
                    );

                    // Récupération de la dernière réservation créée
                    Reservation nouvelleReservation = passagers.get(0)
                            .getReservations()
                            .get(passagers.get(0).getReservations().size() - 1);

                    // Sauvegarde de la réservation dans un fichier CSV
                    GestionFichiers.sauvegarderReservation("reservations.csv", nouvelleReservation);

                    System.out.println("Réservation effectuée et sauvegardée.");
                    break;

                case 6:
                    // Génération d'un rapport statistique
                    Statistiques statistiques = new Statistiques(vols, passagers);
                    statistiques.genererRapport();
                    break;

                case 7:
                    // Sortie du programme
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }

        // Fermeture du scanner
        sc.close();
    }
}