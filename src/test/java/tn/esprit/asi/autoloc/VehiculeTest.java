package tn.esprit.asi.autoloc;

import org.junit.jupiter.api.Test;
import tn.esprit.asi.autoloc.entities.Vehicule;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VehiculeTest {

    @Test
    void settersAndGettersShouldKeepValues() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(1L);
        vehicule.setImmatriculation("123TUN456");
        vehicule.setMarque("Renault");
        vehicule.setModele("Clio");
        vehicule.setTarifJournalier(new BigDecimal("50.00"));

        assertEquals(1L, vehicule.getIdVehicule());
        assertEquals("123TUN456", vehicule.getImmatriculation());
        assertEquals("Renault", vehicule.getMarque());
        assertEquals("Clio", vehicule.getModele());
        assertEquals(new BigDecimal("50.00"), vehicule.getTarifJournalier());
    }

    @Test
    void noArgsConstructorShouldCreateEmptyVehicule() {
        Vehicule vehicule = new Vehicule();
        assertEquals(0L, vehicule.getIdVehicule());
        assertEquals(null, vehicule.getMarque());
    }
}