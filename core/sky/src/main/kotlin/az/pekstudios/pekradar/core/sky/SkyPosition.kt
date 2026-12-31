package az.pekstudios.pekradar.core.sky

/**
 * Where to look, in degrees.
 *
 * @property azimuth 0 is north, 90 east, 180 south, 270 west.
 * @property height 0 is the horizon, 90 straight up. Below the horizon it is negative.
 */
data class SkyPosition(val azimuth: Double, val height: Double)
