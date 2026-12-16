package bowling;
public class DernierTour extends Tour {

	public DernierTour(int numero) {
		super(numero, null);
	}

	//Fin après 3 lancers, ou 2 lancers sans strike ni spare
	@Override
	public boolean estTermine() {
		return nombreDeLancers() == 3
			|| (nombreDeLancers() == 2 && quillesAbattues() < NOMBRE_DE_QUILLES);
	}
	//pas de bonus pour le dernier tour
	
	@Override
	public int score() {
		return quillesAbattues();
	}

	//on remet 10 quilles
	@Override
	protected int quillesDebout() {
		return NOMBRE_DE_QUILLES - quillesAbattues() % NOMBRE_DE_QUILLES;
	}
}
