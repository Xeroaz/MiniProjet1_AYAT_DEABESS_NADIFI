import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestionFichiers {

    // Importe les vols depuis un fichier CSV
    public static void importerVols(String cheminFichier, ArrayList<Vol> vols) {
        try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {

            String ligne;

            // Lecture de la première ligne pour ignorer l'en-tête du fichier CSV
            reader.readLine();

            // Lecture du fichier ligne par ligne
            while ((ligne = reader.readLine()) != null) {

                // Les valeurs sont séparées par des points-virgules
                String[] valeurs = ligne.split(";");

                // Vérifie que la ligne contient bien les 6 informations nécessaires
                if (valeurs.length >= 6) {
                    Vol vol = new Vol(
                            valeurs[0], // numéro du vol
                            valeurs[1], // origine
                            valeurs[2], // destination
                            valeurs[3], // date et heure de départ
                            valeurs[4], // date et heure d'arrivée
                            valeurs[5], // état du vol
                            null,       // avion non stocké dans le fichier CSV
                            null,       // aéroport d'arrivée non stocké
                            null,       // aéroport de départ non stocké
                            new ArrayList<>()
                    );

                    vols.add(vol);
                }
            }

            System.out.println("Vols importés avec succès.");

        } catch (IOException e) {
            System.out.println("Erreur lors de l'importation des vols : " + e.getMessage());
        }
    }

    // Exporte la liste des vols vers un fichier CSV
    public static void exporterVols(String cheminFichier, ArrayList<Vol> vols) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier))) {

            // Écriture de l'en-tête du fichier CSV
            writer.write("numeroVol;origine;destination;dateHeureDepart;dateHeureArrivee;etat");
            writer.newLine();

            // Écriture de chaque vol dans le fichier
            for (Vol vol : vols) {
                writer.write(
                        vol.getNumeroVol() + ";" +
                                vol.getOrigine() + ";" +
                                vol.getDestination() + ";" +
                                vol.getDateHeureDepart() + ";" +
                                vol.getDateHeureArrivee() + ";" +
                                vol.getEtat()
                );

                writer.newLine();
            }

            System.out.println("Vols exportés avec succès.");

        } catch (IOException e) {
            System.out.println("Erreur lors de l'exportation des vols : " + e.getMessage());
        }
    }

    // Sauvegarde une réservation dans un fichier CSV
    public static void sauvegarderReservation(String cheminFichier, Reservation reservation) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(cheminFichier, true))) {

            // Vérifie que la réservation est valide avant de l'écrire
            if (reservation == null) {
                System.out.println("Impossible de sauvegarder une réservation vide.");
                return;
            }

            String nomPassager = "Aucun";
            String numeroVol = "Aucun";

            if (reservation.getPassager() != null) {
                nomPassager = reservation.getPassager().getNom();
            }

            if (reservation.getVol() != null) {
                numeroVol = reservation.getVol().getNumeroVol();
            }

            // Écriture de la réservation dans le fichier CSV
            writer.write(
                    reservation.getNumeroReservation() + ";" +
                            reservation.getDateReservation() + ";" +
                            reservation.getStatut() + ";" +
                            nomPassager + ";" +
                            numeroVol
            );

            writer.newLine();

            System.out.println("Réservation sauvegardée avec succès.");

        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde de la réservation : " + e.getMessage());
        }
    }
}