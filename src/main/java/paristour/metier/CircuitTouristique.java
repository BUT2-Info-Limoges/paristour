package paristour.metier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


public class CircuitTouristique {
	private final List<Monument> monuments = new ArrayList<>();
	private final String nom;

	public CircuitTouristique(String nom) {
		this.nom = Objects.requireNonNull(nom).trim();
		if (this.nom.isBlank())
			throw new IllegalArgumentException("Le nom du circuit est obligatoire.");
	}

	public CircuitTouristique avec(Monument monument) {
		monuments.add(Objects.requireNonNull(monument));
		return this; 
	}

	public int dureeEstimeeEnMinutes() {
		int total = 0; 
		for (Monument m : monuments) { 
			if (m instanceof MonumentAGravir mag) { 
				total += 30; 
				if (mag.nombreMarches() > 300)
					total += 10; 
			} else if (m instanceof Musee musee) {
				total += musee.nombreOeuvres() / 1000; 
			} else if (m instanceof EdificeReligieux er) {
				total += 40;
				if (er.superficieEnMetresCarres() > 4000)
					total += 10;
			} else {
				total += 5; 
			}
		}
		return total; 
	}

	public int nombreMonuments() {
		return this.monuments.size();
	}

	public String listerNomsMonuments() {
		return monuments.stream().map(Monument::nom).collect(Collectors.joining(", "));
	}

	public List<Monument> monuments() {
		return Collections.unmodifiableList(monuments);
	}

	@Override
	public String toString() {
		return nom + " (" + nombreMonuments() + " monuments)";
	}
}

