package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMonoJoueurTest {

	private PartieMonoJoueur partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMonoJoueur();
	}

	@Test
	void exempleDeLaFeuilleDeScore() {
		lancer(10, 7, 3, 9, 0, 10, 8, 2);
		assertEquals(78, partie.score());
	}

	@Test
	void troisStrikesPuisRigole() {
		lancer(10, 10, 10);
		lancerPlusieurs(14, 0);
		assertEquals(60, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void leScoreEstNulAuDebut() {
		assertEquals(0, partie.score());
		assertFalse(partie.estTerminee());
	}

	@Test
	void numeroDuProchainLancer() {
		lancer(4);
		assertEquals(1, partie.numeroTourCourant());
		assertEquals(2, partie.numeroProchainLancer());
	}

	@Test
	void spareAuDernierTourDonneUnLancerEnPlus() {
		lancerPlusieurs(18, 0);
		lancer(7);
		assertTrue(partie.enregistreLancer(3), "Après un spare, le dernier tour continue");
		assertEquals(10, partie.numeroTourCourant());
		assertEquals(3, partie.numeroProchainLancer());
		assertFalse(partie.enregistreLancer(5), "Le troisième lancer termine la partie");
		assertEquals(15, partie.score());
		assertTrue(partie.estTerminee());
		assertEquals(0, partie.numeroProchainLancer());
	}

	@Test
	void strikeAuDernierTourDonneDeuxLancersEnPlus() {
		lancerPlusieurs(18, 0);
		assertTrue(partie.enregistreLancer(10));
		assertTrue(partie.enregistreLancer(3));
		assertFalse(partie.enregistreLancer(4));
		assertEquals(17, partie.score());
		assertTrue(partie.estTerminee());
	}

	@Test
	void pasDeLancerApresUnePartieParfaite() {
		lancerPlusieurs(12, 10);
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(10));
	}

	@Test
	void nombreDeQuillesNegatif() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(-1));
	}

	@Test
	void plusDeDixQuillesEnUnLancer() {
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(11));
	}

	@Test
	void plusDeDixQuillesEnUnTour() {
		lancer(7);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void tropDeQuillesApresUnStrikeAuDernierTour() {
		lancerPlusieurs(18, 0);
		lancer(10, 3);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(8));
	}

	@Test
	void unLancerInvalideNeChangeRien() {
		lancer(7);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
		assertEquals(7, partie.score());
		assertEquals(2, partie.numeroProchainLancer());
	}
	private void lancer(int... quilles) {
		for (int q : quilles) {
			partie.enregistreLancer(q);
		}
	}

	private void lancerPlusieurs(int n, int quilles) {
		for (int i = 0; i < n; i++) {
			partie.enregistreLancer(quilles);
		}
	}
}