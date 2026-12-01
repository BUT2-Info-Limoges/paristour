package paristour.application;

import java.util.LinkedList;
import java.util.List;

import paristour.metier.CoordonneeGPS;
import paristour.metier.EdificeReligieux;
import paristour.metier.Monument;
import paristour.metier.MonumentAGravir;
import paristour.metier.Musee;

public class MainActivite {

	public static void main(String[] args) {

		List<Monument> monuments = new LinkedList<Monument>();
		var tourEiffel = new MonumentAGravir("Tour Eiffel (2ème étage)", new CoordonneeGPS(48.8587, 2.2918), 674);
		var arcDeTriomphe = new MonumentAGravir("Arc de Triomphe", new CoordonneeGPS(48.8738, 2.2950), 284);
		var leLouvre = new Musee("Louvre", new CoordonneeGPS(48.8606, 2.3376), 380000);
		var notreDame = new EdificeReligieux("Notre-Dame", new CoordonneeGPS(48.8530, 2.3499), 4800);

		monuments.add(tourEiffel);
		monuments.add(arcDeTriomphe);
		monuments.add(leLouvre);
		monuments.add(notreDame);

		for (Monument monument : monuments) {
			System.out.println(activite(monument));
		}
	}

	public static String activite(Monument monument) {
		if (monument instanceof MonumentAGravir) {
			MonumentAGravir m = (MonumentAGravir) monument;
			return "Prépare-toi à gravir %d".formatted(m.nombreMarches());
		} else if (monument instanceof Musee) {
			Musee m = (Musee) monument;
			return "Plonge dans la culture avec %d œuvres à admirer.".formatted(m.nombreOeuvres());
		} else if (monument instanceof EdificeReligieux) {
			EdificeReligieux e = (EdificeReligieux) monument;
			return "Entre dans le silence sacré d’un lieu de %d m².".formatted(e.superficieEnMetresCarres());
		} else {
			throw new IllegalArgumentException("Monument inconnu !");
		}
	}
}
