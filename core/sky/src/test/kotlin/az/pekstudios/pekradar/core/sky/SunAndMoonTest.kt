package az.pekstudios.pekradar.core.sky

import com.google.common.truth.Truth.assertWithMessage
import org.junit.Test
import java.time.Instant
import kotlin.math.abs
import kotlin.math.cos

class SunAndMoonTest {

    @Test
    fun `the Sun is where JPL says`() = assertPlaces(body = "SUN", calculate = ::sunAt)

    @Test
    fun `the Moon is where JPL says`() = assertPlaces(body = "MOON", calculate = ::moonAt)

    private fun assertPlaces(body: String, calculate: (Instant, Place) -> SkyPosition) {
        val known = testLines("sun-moon-jpl.csv").map { it.split(";") }.filter { it[0] == body }
        assertWithMessage("known places").that(known).hasSize(25)

        known.forEach { row ->
            val (name, latitude, longitude) = row.subList(1, 4)
            val (time, azimuth, height) = row.subList(4, 7)
            val found = calculate(Instant.parse(time), Place(latitude.toDouble(), longitude.toDouble()))

            assertWithMessage("height in $name at $time")
                .that(found.height).isWithin(ALLOWED_DEGREES).of(height.toDouble())
            // High up a step to the side is a big change of the azimuth but a small one in the sky.
            val aside = turnBetween(found.azimuth, azimuth.toDouble()) * cos(Math.toRadians(found.height))
            assertWithMessage("azimuth in $name at $time").that(aside).isAtMost(ALLOWED_DEGREES)
        }
    }

    private fun turnBetween(one: Double, other: Double): Double = abs((one - other + 540) % 360 - 180)

    private companion object {
        /** A fifth of the Moon's width. */
        const val ALLOWED_DEGREES = 0.1
    }
}
