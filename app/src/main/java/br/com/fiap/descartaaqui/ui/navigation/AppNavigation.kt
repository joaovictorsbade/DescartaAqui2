package br.com.fiap.descartaaqui.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fiap.descartaaqui.ui.screens.*

@Composable
fun AppNavigation(
    isDarkMode: Boolean,
    onThemeChange: (Boolean) -> Unit,
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(navController, isDarkMode, onThemeChange, selectedLanguage, onLanguageChange)
        }
        composable("escolhaLixo") {
            EscolhaLixoScreen(navController, isDarkMode, onThemeChange, selectedLanguage, onLanguageChange)
        }
        composable("dicas") {
            DicasScreen(navController, isDarkMode, onThemeChange, selectedLanguage, onLanguageChange)
        }
        composable("pontoDescarte") { PontoDescarteScreen(navController) }
        composable("ConfiguracaoScreen") {
            ConfiguracaoScreen(navController)
        }
        composable("mapa/{tipoLixo}") { backStackEntry ->
            val tipoLixo = backStackEntry.arguments?.getString("tipoLixo") ?: "Desconhecido"
            MapaScreen(navController, tipoLixo)
        }
    }
}
