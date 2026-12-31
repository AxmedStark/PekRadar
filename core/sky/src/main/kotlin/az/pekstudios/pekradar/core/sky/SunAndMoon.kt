package az.pekstudios.pekradar.core.sky

import io.github.cosinekitty.astronomy.Aberration
import io.github.cosinekitty.astronomy.Body
import io.github.cosinekitty.astronomy.EquatorEpoch
import io.github.cosinekitty.astronomy.Observer
import io.github.cosinekitty.astronomy.Refraction
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.equator
import io.github.cosinekitty.astronomy.horizon
import java.time.Instant

fun sunAt(time: Instant, place: Place): SkyPosition = positionOf(Body.Sun, time, place)

fun moonAt(time: Instant, place: Place): SkyPosition = positionOf(Body.Moon, time, place)

/**
 * Without the bending of light in the air. At the horizon it lifts everything by half a degree,
 * higher up by almost nothing.
 */
private fun positionOf(body: Body, time: Instant, place: Place): SkyPosition {
    val moment = Time.fromMillisecondsSince1970(time.toEpochMilli())
    val observer = Observer(place.latitude, place.longitude, height = 0.0)
    val sky = equator(body, moment, observer, EquatorEpoch.OfDate, Aberration.Corrected)
    val seen = horizon(moment, observer, sky.ra, sky.dec, Refraction.None)
    return SkyPosition(azimuth = seen.azimuth, height = seen.altitude)
}
