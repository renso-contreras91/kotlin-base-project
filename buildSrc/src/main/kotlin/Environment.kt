import module.ModuleAppConfig
import module.ModuleCommonConfig
import java.util.Properties

object Environment {

    private val baseUrl = mapOf(
        BuildEnums.FlavorEnum.Dev to quote(value = "https://yala-backend.onrender.com/"),
        BuildEnums.FlavorEnum.Prod to quote(value = "https://yala-back-production.up.railway.app/")
    )

    private fun quote(
        value: String
    ): String = "\"$value\""

    fun getBaseUrl(
        flavorEnum: BuildEnums.FlavorEnum
    ): String {
        return baseUrl.getValue(key = flavorEnum)
    }

    fun getModuleAppConfig(): Map<BuildEnums.FlavorEnum, ModuleAppConfig> {
        return mapOf(
            BuildEnums.FlavorEnum.Dev to ModuleAppConfig(
                applicationId = "com.pe.yala.development",
                appName = "Android desarrollo"
            ),
            BuildEnums.FlavorEnum.Prod to ModuleAppConfig(
                applicationId = "com.pe.yala",
                appName = "Android"
            )
        )
    }

    fun getModuleCommonConfig(
        keystoreProperties: Properties
    ): Map<BuildEnums.FlavorEnum, ModuleCommonConfig> {
        return mapOf(
            BuildEnums.FlavorEnum.Dev to ModuleCommonConfig(
                versionName = quote(value = Config.versionName),
                versionCode = quote(value = Config.versionCode.toString()),
                supportEmail = requireNotNull(
                    value = keystoreProperties["SUPPORT_EMAIL"]
                ) { "Missing SUPPORT_EMAIL in app.properties" }.toString(),
            ),
            BuildEnums.FlavorEnum.Prod to ModuleCommonConfig(
                versionName = quote(value = Config.versionName),
                versionCode = quote(value = Config.versionCode.toString()),
                supportEmail = requireNotNull(
                    value = keystoreProperties["SUPPORT_EMAIL"]
                ) { "Missing SUPPORT_EMAIL in app.properties" }.toString(),
            )
        )
    }
}
