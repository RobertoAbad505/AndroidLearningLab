package com.roberto.androidlearninglab.navigation

import android.widget.Toast
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.roberto.androidlearninglab.ui.about.AboutScreen
import com.roberto.androidlearninglab.ui.catas.CatasScreen
import com.roberto.androidlearninglab.ui.home.HomeScreen
import com.roberto.androidlearninglab.ui.publicip.MyIPScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
   val navController = rememberNavController()
   val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME,
        modifier = modifier
    ) {

        //home
        composable(AppRoutes.HOME){
            HomeScreen(
                onTopicClick =  { topic ->
                    val route = topic.route
                    if (route != null) {
                        navController.navigate(route)
                    } else {
                        Toast.makeText(
                            context,
                            "${topic.title} is coming soon!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                }
            )

        }

        //About
        composable(AppRoutes.ABOUT) {
            AboutScreen()
        }

        //Catas
        composable(AppRoutes.CATAS) {
            CatasScreen()
        }

        //My public ip
        composable(AppRoutes.MY_PUBLIC_IP) {
            MyIPScreen()
        }

    }
}