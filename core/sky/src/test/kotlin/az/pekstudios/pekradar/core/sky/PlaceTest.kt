package az.pekstudios.pekradar.core.sky

import org.junit.Assert.assertThrows
import org.junit.Test

class PlaceTest {

    @Test
    fun `the poles and the date line are places`() {
        Place(latitude = 90.0, longitude = 180.0)
        Place(latitude = -90.0, longitude = -180.0)
    }

    @Test
    fun `a latitude past the pole is refused`() {
        assertThrows(IllegalArgumentException::class.java) { Place(latitude = 90.1, longitude = 0.0) }
    }

    @Test
    fun `a longitude past the date line is refused`() {
        assertThrows(IllegalArgumentException::class.java) { Place(latitude = 0.0, longitude = -180.1) }
    }

    @Test
    fun `numbers that are not numbers are refused`() {
        assertThrows(IllegalArgumentException::class.java) { Place(latitude = Double.NaN, longitude = 0.0) }
    }
}
