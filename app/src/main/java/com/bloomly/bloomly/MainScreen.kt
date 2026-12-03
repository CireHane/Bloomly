package com.bloomly.bloomly

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bloomly.bloomly.cart.CartRoute
import com.bloomly.bloomly.category.CategoryScreen
import com.bloomly.bloomly.category.search.CategorySearchRoute
import com.bloomly.bloomly.home.HomeRoute
import com.bloomly.bloomly.login.LoginRoute
import com.bloomly.bloomly.login.LoginScreen
import com.bloomly.bloomly.product.ProductRoute
import com.bloomly.bloomly.profile.ProfileRoute
import kotlinx.coroutines.launch

@Preview
@Composable
fun MainScreen(){
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        bottomBar = { BottomBar(currentRoute, navController) },
        snackbarHost = { SnackbarHost(snackbarHostState)  },
        modifier = Modifier
            .fillMaxSize()
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Home.route,
            modifier = Modifier.padding(padding)
        ){
            composable(Routes.Home.route) {
                HomeRoute (
                    onNavSearch = {
                        navController.navigate(Routes.Search.route){
                            launchSingleTop = true
                        }
                    },
                    onNavBuket = {
                        navController.navigate(Routes.Buket.route){
                            launchSingleTop = true
                        }
                    },
                    onNavHamper = {
                        navController.navigate(Routes.Hamper.route){
                            launchSingleTop = true
                        }
                    },
                    onNavUang = {
                        navController.navigate(Routes.Uang.route){
                            launchSingleTop = true
                        }
                    },
                    onNavPromo = {
                        navController.navigate(Routes.Promo.route){
                            launchSingleTop = true
                        }
                    },
                    onNavPopular = {
                        navController.navigate(Routes.Popular.route){
                            launchSingleTop = true
                        }
                    },
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                ) {  }
            }
            composable(Routes.Category.route) {
                CategoryScreen(
                    onBack = {navController.popBackStack()},
                    onClickFlower = {
                        navController.navigate(Routes.Buket.route){
                            launchSingleTop = true
                        }
                    },
                    onClickHamper = {
                        navController.navigate(Routes.Hamper.route){
                            launchSingleTop = true
                        }
                    },
                    onClickMoney = {
                        navController.navigate(Routes.Uang.route){
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(Routes.Buket.route){
                CategorySearchRoute(
                    filterStart = "bunga",
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                )
            }
            composable(Routes.Hamper.route){
                CategorySearchRoute(
                    filterStart = "hamper",
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                )
            }
            composable(Routes.Uang.route){
                CategorySearchRoute(
                    filterStart = "uang",
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                )
            }
            composable(Routes.Promo.route){
                CategorySearchRoute(
                    promoStart = true,
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                )
            }
            composable(Routes.Popular.route){
                CategorySearchRoute(
                    sortStart = "Terlaris",
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    },
                )
            }
            composable(Routes.Search.route){
                CategorySearchRoute(
                    onBack = { navController.popBackStack() },
                    onSearch = {text -> print(text)},
                    onNavItems = { id ->
                        navController.navigate(Routes.Product.createRoute(id))
                    }
                )
            }
            composable(Routes.Login.route) {
                LoginRoute(
                    onSubmit = {
                        navController.navigate(Routes.Home.route){
                        launchSingleTop = true
                        }
                    },
                    onRegister = {},
                    onBack = {
                        navController.navigate(Routes.Home.route){
                            launchSingleTop = true
                            popUpTo(Routes.Home.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable(Routes.Profile.route){
                ProfileRoute(
                    onBack = {navController.popBackStack()},
                    onLoggedOut = {
                        navController.navigate(Routes.Login.route) {
                            launchSingleTop = true
                            popUpTo(Routes.Home.route) {
                                inclusive = true
                            }
                        }
                    },
                    onClickEdit = {}
                )
            }

            composable(
                Routes.Cart.route,
                arguments = listOf(navArgument("id") {type = NavType.StringType})
            )
            {
                CartRoute (
                    onBack = {navController.popBackStack()},
                    onNavBuy = {
                        navController.navigate(Routes.Home.route){
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                Routes.Product.route,
                arguments = listOf(navArgument("id") {type = NavType.StringType})
            )
            {
                ProductRoute(
                    onBack = {navController.popBackStack()},
                    onNavBuy = { id ->
                        navController.navigate(Routes.Cart.createRoute(id))
                    }
                )
            }
        }
    }
}

@Composable
fun BottomBar(currentRoute: String?, navController: NavController){

    AnimatedVisibility(
//        visible = true,
        visible = currentRoute != Routes.Login.route,
        content = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primary
            ){
                NavItems.forEach { item -> //https://developer.android.com/guide/navigation/backstack#pop-actions
                    NavigationBarItem(
                        selected = false,
                        alwaysShowLabel = true,
                        onClick = {
                            navController.navigate(item.route){
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(
                            painter =
                                if(currentRoute == item.route){
                                    painterResource(item.iconFilled)
                                }
                                else{
                                    painterResource(item.icon)
                                },
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )},
                        label = {Text(
                            text = item.label,
                            fontWeight =
                                if(currentRoute == item.route){
                                    FontWeight.Bold
                                }
                                else{
                                    FontWeight.Normal
                                }
                            )
                        }
                    )
                }
            }
        }
    )
}