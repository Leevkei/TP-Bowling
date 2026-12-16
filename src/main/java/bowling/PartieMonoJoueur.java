package bowling;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {
	private static final int NOMBRE_DE_TOURS = 10;
	private Tour tourCourant;
	private final Tour premierTour;

	/**
	 * Constructeur
	 */
	public PartieMonoJoueur() {
		Tour tour = new DernierTour(NOMBRE_DE_TOURS);
		for (int numero = NOMBRE_DE_TOURS - 1; numero >= 1; numero--) {
			tour = new Tour(numero, tour);
		}
		premierTour = tour;
		tourCourant = premierTour;
	}

	/**
	 * Cette méthode doit être appelée à chaque lancer de boule
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
	 * @throws IllegalStateException si la partie est terminée
	 * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon	
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		boolean continueTour = tourCourant.enregistreLancer(nombreDeQuillesAbattues);
		if (!continueTour) {
			tourCourant = tourCourant.getSuivant();
		}
		return continueTour;
	}

	/**
	 * Cette méthode donne le score du joueur.
	 * Si la partie n'est pas terminée, on considère que les lancers restants
	 * abattent 0 quille.
	 * @return Le score du joueur
	 */
	public int score() {
		int s=0;
		for(Tour t = premierTour; t != null; t = t.getSuivant()) {
			s += t.score();
		}
		return s;
	}

	/**
	 * @return vrai si la partie est terminée pour ce joueur, faux sinon
	 */
	public boolean estTerminee() {
		return tourCourant==null;
	}


	/**
	 * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
	 */
	public int numeroTourCourant() {
		if (estTerminee()) {
			return 0;
		}
		return tourCourant.getNumero();
	}

	/**
	 * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
	 *         est fini
	 */
	public int numeroProchainLancer() {
		if (estTerminee()) {
			return 0;
		}
		return tourCourant.nombreDeLancers() + 1;
	}
}
