package module

import java.io.File
import java.io.FileInputStream
import java.util.Properties

object PropertyLoader {
    fun loadProperties(
        file: File
    ): Properties {
        return Properties().apply {
            load(FileInputStream(file))
        }
    }
}