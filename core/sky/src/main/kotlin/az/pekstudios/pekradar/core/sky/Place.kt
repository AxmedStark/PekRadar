package az.pekstudios.pekradar.core.sky

/** A place on the ground, in degrees. North and east are positive. */
data class Place(val latitude: Double, val longitude: Double) {
    init {
        require(latitude in -90.0..90.0) { "A latitude is between -90 and 90 degrees." }
        require(longitude in -180.0..180.0) { "A longitude is between -180 and 180 degrees." }
    }
}
