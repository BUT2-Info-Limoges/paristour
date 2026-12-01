package paristour.metier;

import paristour.metier.CoordonneeGPS;

public class CoordonneeGPSBuilder {
	private double latitude;
	private double longitude;

	public static CoordonneeGPSBuilder uneCoordonneeGPS() {
		return new CoordonneeGPSBuilder();
	}

	public CoordonneeGPSBuilder avecLatitude(double latitude) {
		this.latitude = latitude;
		return this;
	}

	public CoordonneeGPSBuilder avecLongitude(double longitude) {
		this.longitude = longitude;
		return this;
	}

	// on pourrait renommer cette méthode construire
	// si on ne veut pas de franglais
	// … mais comme c'est un pattern test data builder, le terme build() étant
	// communément utilisé pour ce pattern et dans le code, ce terme n'est pas
	// choquant, au contraire il permet d’insister sur l’intention du test data
	// builder ;-)
	public CoordonneeGPS build() {
		return new CoordonneeGPS(latitude, longitude);
	}
}
