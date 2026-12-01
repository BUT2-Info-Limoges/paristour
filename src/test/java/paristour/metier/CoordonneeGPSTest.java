package paristour.metier;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoordonneeGPSTest {

	@Test
	void cree_une_coordonnee_gps_pour_la_tour_eiffel() {
		// Arrange + Act
		CoordonneeGPS coord = CoordonneeGPSBuilder.uneCoordonneeGPS().avecLatitude(48.8587).avecLongitude(2.2918)
				.build();

		// Assert
		assertEquals(48.8587, coord.latitude());
		assertEquals(2.2918, coord.longitude());

		// on pourrait indiquer un seuil de tolérance sur les doubles
		/*
		 * double epsilon = 1e-6; assertEquals(48.8587, coord.latitude(), epsilon,
		 * "latitude incorrecte"); assertEquals(2.2918, coord.longitude(), epsilon,
		 * "longitude incorrecte");
		 */
	}

	@Test
	void refuse_latitude_hors_bornes() {
		var ex = assertThrows(IllegalArgumentException.class, () -> new CoordonneeGPS(123.0, 2.0));
		assertTrue(ex.getMessage().contains("latitude"));
	}
}
