package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TourTest {

	private Tour dernier;
	private Tour neuvieme;

	@BeforeEach
	void setUp() {
		dernier = new DernierTour(10);
		neuvieme = new Tour(9, dernier);
	}

	@Test
	void unStrikeTermineUnTourNormal() {
		assertFalse(neuvieme.enregistreLancer(10));
		assertTrue(neuvieme.estTermine());
		assertEquals(1, neuvieme.nombreDeLancers());
	}

	@Test
	void pasDeLancerDansUnTourTermine() {
		neuvieme.enregistreLancer(10);
		assertThrows(IllegalStateException.class, () -> neuvieme.enregistreLancer(0));
	}

	@Test
	void leBonusDuSpareVientDuTourSuivant() {
		neuvieme.enregistreLancer(6);
		neuvieme.enregistreLancer(4);
		assertEquals(10, neuvieme.score(), "Le tour suivant n'est pas encore joué");
		dernier.enregistreLancer(5);
		assertEquals(15, neuvieme.score());
	}

	@Test
	void leBonusDuStrikePrendDeuxLancers() {
		neuvieme.enregistreLancer(10);
		dernier.enregistreLancer(10);
		dernier.enregistreLancer(10);
		dernier.enregistreLancer(10);
		assertEquals(30, neuvieme.score());
		assertEquals(30, dernier.score());
	}
}