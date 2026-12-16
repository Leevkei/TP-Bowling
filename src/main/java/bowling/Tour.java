package bowling;
import java.util.List;
import java.util.ArrayList;


public class Tour {
	protected static final int NOMBRE_DE_QUILLES = 10;

	private final int numero;
	private final Tour suivant;
	private final List<Integer> lancers = new ArrayList<>();

	public Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}
	public boolean enregistreLancer(int quilles) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour est terminé");
		}
		if (quilles < 0 || quilles > quillesDebout()) {
			throw new IllegalArgumentException("Nombre de quilles invalide : " + quilles);
		}
		lancers.add(quilles);
		return !estTermine();
	}

	public boolean estTermine() {
		return estUnStrike() || nombreDeLancers() == 2;
	}

	public int score() {
		int bonus = 0;
		if (estUnStrike()) {
			bonus = suivant.sommeProchainsLancers(2);
		} else if (estUnSpare()) {
			bonus = suivant.sommeProchainsLancers(1);
		}
		return quillesAbattues() + bonus;
	}
	protected int sommeProchainsLancers(int n) {
		int somme = 0;
		int pris = Math.min(n, nombreDeLancers());
		for (int i = 0; i < pris; i++) {
			somme += lancers.get(i);
		}
		if (pris < n && suivant != null) {
			somme += suivant.sommeProchainsLancers(n - pris);
		}
		return somme;
	}

	protected int quillesDebout() {
		return NOMBRE_DE_QUILLES - quillesAbattues();
	}

	protected int quillesAbattues() {
		int total = 0;
		for (int quilles : lancers) {
			total += quilles;
		}
		return total;
	}

	private boolean estUnStrike() {
		return nombreDeLancers() == 1 && quillesAbattues() == NOMBRE_DE_QUILLES;
	}

	private boolean estUnSpare() {
		return nombreDeLancers() == 2 && quillesAbattues() == NOMBRE_DE_QUILLES;
	}

	public int nombreDeLancers() {
		return lancers.size();
	}

	public int getNumero() {
		return numero;
	}

	public Tour getSuivant() {
		return suivant;
	}

}
