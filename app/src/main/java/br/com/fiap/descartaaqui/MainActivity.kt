package br.com.fiap.descartaaqui

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import br.com.fiap.descartaaqui.ui.navigation.AppNavigation
import br.com.fiap.descartaaqui.ui.theme.DescartaAquiTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            var selectedLanguage by remember { mutableStateOf("pt") }

            val context = LocalContext.current

            // Aplica o idioma selecionado
            LaunchedEffect(selectedLanguage) {
                val locale = Locale(selectedLanguage)
                Locale.setDefault(locale)
                val config = Configuration()
                config.setLocale(locale)
                context.resources.updateConfiguration(config, context.resources.displayMetrics)
            }

            DescartaAquiTheme(darkTheme = isDarkMode) {
                AppNavigation(
                    isDarkMode = isDarkMode,
                    onThemeChange = { isDarkMode = it },
                    selectedLanguage = selectedLanguage,
                    onLanguageChange = { selectedLanguage = it }
                )
            }
        }
    }
}
