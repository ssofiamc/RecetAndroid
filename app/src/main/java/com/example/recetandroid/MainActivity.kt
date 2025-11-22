package com.example.recetandroid

import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import com.example.recetandroid.ui.theme.RecetAndroidTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.recetandroid.database.viewmodels.RandomMealViewModel
import com.example.recetandroid.services.models.Meal

lateinit var content: () -> Unit

class MainActivity : ComponentActivity() {

    private val  randomMealViewModel by lazy { RandomMealViewModel(this) }
}
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isLoadMeal by remember { mutableStateOf<Boolean>(false) }
            var meals by remember { mutableStateListOf<List<Meal>>(emptyList()) }

            if (!isLoadMeal) {
                RandomMealViewModel.getMealRandom(



        }
        }
}


@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(
        navController, startDestination = "random"
    ) {
        composable ("random") {
            val vm: RandomMealViewModel = hiltViewModel()
            RandomMealScreen(vm=vm,
                onGoToFavorites = {navController.navigate("favorites")}
                )
        }
        composable("favorites") {
            val vm: RandomMealViewModel = hiltViewModel()
            FavoritesScreen(vm=vm,
                onSelect = {fav -> navController.navigate("detail/${fav.idMeal}")
                }
            )
    }
        composable (
            route = "detail/{mealId}",
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) { backStack ->
            val mealId = backStack.arguments?.getString("id")
            val vm: FavoritesViewModel = hiltViewModel()

            FavoriteDetailScreen(
                id = mealId,
                name = null,
                vm=vm)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RecetAndroidTheme {
        Greeting("Android")
    }
}