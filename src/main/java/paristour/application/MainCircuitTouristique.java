package paristour.application;

import paristour.metier.CircuitTouristique;
import paristour.metier.CoordonneeGPS;
import paristour.metier.EdificeReligieux;
import paristour.metier.MonumentAGravir;
import paristour.metier.Musee;

public class MainCircuitTouristique {
	public static void main(String[] args) {

		var tourEiffel = new MonumentAGravir("Tour Eiffel (2ème étage)", new CoordonneeGPS(48.8587, 2.2918), 674);
		var arcDeTriomphe = new MonumentAGravir("Arc de Triomphe", new CoordonneeGPS(48.8738, 2.2950), 284);
		var leLouvre = new Musee("Louvre", new CoordonneeGPS(48.8606, 2.3376), 380000);
		var notreDame = new EdificeReligieux("Notre-Dame", new CoordonneeGPS(48.8530, 2.3499), 4800);

		CircuitTouristique circuitALOeil = new CircuitTouristique("Circuit organisé par l'OEIL");
		circuitALOeil.avec(tourEiffel);
		circuitALOeil.avec(arcDeTriomphe);
		circuitALOeil.avec(leLouvre);
		circuitALOeil.avec(notreDame);

		int duree = circuitALOeil.dureeEstimeeEnMinutes();

		System.out.println("À propos de : " + circuitALOeil);
		System.out.println(" --- " + circuitALOeil.listerNomsMonuments() + " --- ");
		System.out.println("Durée estimée : " + duree + " minutes.");
	}
}