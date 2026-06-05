import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class PassagerTest {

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
    }

    @Test
    void testListeReservationsVideAuDepart() {
        assertTrue(passager.getReservations().isEmpty());
    }

    @Test
    void testPasseport() {
        assertEquals("AB123", passager.getPasseport());
    }

    @Test
    void testReserverVolAjouteReservationAuPassager() {
        passager.reserverVol(1, "18/04/2025", "En attente", vol);

        assertEquals(1, passager.getReservations().size());
    }

    @Test
    void testReserverVolAjouteReservationAuVol() {
        passager.reserverVol(1, "18/04/2025", "En attente", vol);

        assertEquals(1, vol.getReservations().size());
    }

    @Test
    void testAnnulerReservation() {
        passager.reserverVol(1, "18/04/2025", "En attente", vol);

        passager.annulerReservation(1);

        assertTrue(passager.getReservations().isEmpty());
        assertTrue(vol.getReservations().isEmpty());
    }

    @Test
    void testToStringContientNomEtPasseport() {
        String texte = passager.toString();

        assertTrue(texte.contains("Alice"));
        assertTrue(texte.contains("AB123"));
    }
}