package az.pekstudios.pekradar.core.sky

/** The lines of a file in the test resources, without the notes at its top. */
internal fun testLines(file: String): List<String> =
    checkNotNull(object {}.javaClass.getResource("/$file")) { "There is no $file in the test resources." }
        .readText()
        .lines()
        .filterNot { it.isBlank() || it.startsWith("#") }
