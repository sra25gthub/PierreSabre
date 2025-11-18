package histoire;

public class HistoireTP4 {
	public static void main(String[] args) {

		System.out.println("=== Test de la classe Humain ===");

		Humain prof = new Humain("Prof", "kombucha", 54);
		prof.direBonjour();
		prof.acheter("une boisson", 12);
		prof.boire();
		prof.acheter("un jeu", 2);
		prof.parler("Je n'ai plus que " + prof.getArgent()
				+ " sous en poche. Je ne peux même pas m'offrir un kimono à 50 sous.");

		System.out.println("\n=== Test de la classe Commercant ===");

		Commercant marco = new Commercant("Marco", 20);
		marco.direBonjour();
		int argentExtorque = marco.seFaireExtorquer();
		marco.recevoir(15);
		marco.boire();

		System.out.println("\n=== Test de la classe Yakuza ===");

		Yakuza yakuLeNoir = new Yakuza("Yaku Le Noir", "whisky", 30, "Warsong");
		yakuLeNoir.direBonjour();
		yakuLeNoir.parler("Tiens, tiens, ne serait-ce pas un faible marchand qui passe par là ?");
		yakuLeNoir.parler("Marco, si tu tiens à la vie donne moi ta bourse !");
		yakuLeNoir.extorquer(marco);

		System.out.println("\n=== Test de la classe Ronin ===");

		Ronin roro = new Ronin("Roro", "shochu", 60);
		roro.direBonjour();
		roro.donner(marco);

		System.out.println("\n=== Test des duels ===");

		System.out.println("--- Premier duel ---");
		roro.provoquer(yakuLeNoir);

		System.out.println("--- Deuxième duel ---");

		Yakuza yakuLeNoir2 = new Yakuza("Yaku Le Noir", "whisky", 45, "Warsong");
		yakuLeNoir2.gagnerArgent(15);
		yakuLeNoir2.setReputation(4);
		roro.provoquer(yakuLeNoir2);

	}

}
