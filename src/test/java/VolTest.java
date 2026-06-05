import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class VolTest {

    private Vol vol;

    @BeforeEach
    void setUp() {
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
    }

    @Test
    void testNumeroVol() {
        assertEquals("AF123", vol.getNumeroVol());
    }

    @Test
    void testOrigineDestination() {
        assertEquals("Paris", vol.getOrigine());
        assertEquals("New York", vol.getDestination());
    }

    @Test
    void testAnnulerVol() {
        vol.annulerVol();

        assertEquals("Annulé", vol.getEtat());
    }

    @Test
    void testModifierVol() {
        vol.modifierVol(
                "Lyon",
                "Tokyo",
                "20/04/2025 08:00",
                "20/04/2025 22:00",
                "Prévu"
        );

        assertEquals("Lyon", vol.getOrigine());
        assertEquals("Tokyo", vol.getDestination());
        assertEquals("20/04/2025 08:00", vol.getDateHeureDepart());
        assertEquals("20/04/2025 22:00", vol.getDateHeureArrivee());
        assertEquals("Prévu", vol.getEtat());
    }

    @Test
    void testAjouterReservation() {
        Passager passager = new Passager("AB123", "P001", "Alice", "Paris", "0612345678");
        Reservation reservation = new Reservation(1, "18/04/2025", "En attente", vol, passager);

        vol.ajouterReservation(reservation);

        assertEquals(1, vol.getReservations().size());
        assertEquals(reservation, vol.getReservations().get(0));
    }
}