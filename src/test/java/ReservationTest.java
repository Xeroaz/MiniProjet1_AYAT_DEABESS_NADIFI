import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    private Reservation reservation;
    private Passager passager;
    private Vol vol;

    @BeforeEach
    void setUp() {
        passager = new Passager(
                "AB123",
                "P001",
                "Alice",
                "Paris",
                "0612345678"
        );

        vol = new Vol(
                "AF123",
                "Paris",
                "New York",
                "18/04/2025 10:00",
                "18/04/2025 22:00",
                "Prévu",
                null,
                null,
                null,
                new ArrayList<>()
        );

        reservation = new Reservation(
                1,
                "18/04/2025",
                "En attente",
                vol,
                passager
        );
    }

    @Test
    void testNumeroReservation() {
        assertEquals(1, reservation.getNumeroReservation());
    }

    @Test
    void testDateReservation() {
        assertEquals("18/04/2025", reservation.getDateReservation());
    }

    @Test
    void testStatutInitial() {
        assertEquals("En attente", reservation.getStatut());
    }

    @Test
    void testConfirmerReservation() {
        reservation.confirmerReservation();

        assertEquals("Confirmé", reservation.getStatut());
    }

    @Test
    void testAnnulerReservation() {
        reservation.annulerReservation();

        assertEquals("Annulé", reservation.getStatut());
    }

    @Test
    void testPassagerAssocie() {
        assertEquals("Alice", reservation.getPassager().getNom());
    }

    @Test
    void testVolAssocie() {
        assertEquals("AF123", reservation.getVol().getNumeroVol());
    }

    @Test
    void testModifierReservation() {
        Vol nouveauVol = new Vol(
                "AF456",
                "Paris",
                "Tokyo",
                "20/04/2025 08:00",
                "20/04/2025 22:00",
                "Prévu",
                null,
                null,
                null,
                new ArrayList<>()
        );

        reservation.modifierReservation("19/04/2025", "Confirmé", nouveauVol);

        assertEquals("19/04/2025", reservation.getDateReservation());
        assertEquals("Confirmé", reservation.getStatut());
        assertEquals("AF456", reservation.getVol().getNumeroVol());
    }
}