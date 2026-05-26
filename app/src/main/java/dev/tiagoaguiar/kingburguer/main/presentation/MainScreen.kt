package dev.tiagoaguiar.kingburguer.main.presentation

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dev.tiagoaguiar.kingburguer.R
import dev.tiagoaguiar.kingburguer.core.presentation.Screen
import dev.tiagoaguiar.kingburguer.home.presentation.HomeScreen
import dev.tiagoaguiar.kingburguer.home.presentation.HomeViewModel
import dev.tiagoaguiar.kingburguer.product.presentation.ProductScreen
import dev.tiagoaguiar.kingburguer.product.presentation.ProductViewModel
import dev.tiagoaguiar.kingburguer.profile.presentation.ProfileScreen
import dev.tiagoaguiar.kingburguer.profile.presentation.ProfileViewModel
import dev.tiagoaguiar.kingburguer.compose.theme.KingBurguerTheme
import dev.tiagoaguiar.kingburguer.coupon.presentation.CouponScreen
import dev.tiagoaguiar.kingburguer.coupon.presentation.CouponViewModel
import dev.tiagoaguiar.kingburguer.clube.presentation.ClubeScreen
import dev.tiagoaguiar.kingburguer.extrato.presentation.ExtratoScreen

@Composable
fun MainScreen(
    viewModel: MainViewModel = viewModel(),
    onNavigateToLogin: () -> Unit,
) {
    val shouldQuit = viewModel.uiStorage.collectAsState().value
    if (shouldQuit) {
        viewModel.reset()
        onNavigateToLogin()
    }
    MainScreen(onLogoutClick = {
        viewModel.logout()
    })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onLogoutClick: () -> Unit,
) {
    val navController = rememberNavController()
    var titleTopBarId by remember { mutableIntStateOf(R.string.menu_home) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    LaunchedEffect(currentRoute) {
        titleTopBarId = when (currentRoute) {
            Screen.HOME.route -> R.string.menu_home
            Screen.COUPON.route -> R.string.menu_coupon
            Screen.CLUBE.route -> R.string.menu_clube
            Screen.EXTRATO.route -> R.string.menu_extrato
            Screen.PROFILE.route -> R.string.menu_profile
            else -> titleTopBarId
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(stringResource(titleTopBarId))
                    },
                    navigationIcon = {
                        if (currentRoute == Screen.EXTRATO.route) {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = stringResource(R.string.back),
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        } else {
                            Icon(
                                painter = painterResource(R.drawable.logo),
                                contentDescription = stringResource(R.string.app_name),
                                tint = Color.Unspecified,
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(imageVector = Icons.Filled.Person, contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary)
                        }
                        IconButton(onClick = onLogoutClick) {
                            Icon(imageVector = Icons.Filled.PowerSettingsNew, contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    },
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            },
            bottomBar = {
                if (currentRoute != Screen.EXTRATO.route) {
                    MainBottomNavigation(navController) { titleId ->
                        titleTopBarId = titleId
                    }
                }
            },
        ) { contentPadding ->
            MainContentScreen(navController, contentPadding, onLogoutClick)
        }
    }
}

data class NavigationItem(
    @StringRes val title: Int,
    val icon: ImageVector,
    val router: Screen
)

@Composable
fun MainBottomNavigation(navController: NavHostController, onNavigationChanged: (Int) -> Unit) {
    val navigationItems = listOf(
        NavigationItem(
            title = R.string.menu_home,
            icon = Icons.Default.Home,
            router = Screen.HOME
        ),
        NavigationItem(
            title = R.string.menu_coupon,
            icon = Icons.Default.ShoppingCart,
            router = Screen.COUPON
        ),
        NavigationItem(
            title = R.string.menu_clube,
            icon = Icons.Default.Star,
            router = Screen.CLUBE
        ),
        NavigationItem(
            title = R.string.menu_profile,
            icon = Icons.Default.Person,
            router = Screen.PROFILE
        )
    )

    BottomNavigation(
        backgroundColor = MaterialTheme.colorScheme.background
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        navigationItems.forEach { item ->
            BottomNavigationItem(
                selected = currentRoute == item.router.route,
                onClick = {
                    if (currentRoute != item.router.route) {
                        navController.navigate(item.router.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }

                            launchSingleTop = true
                            restoreState = true
                        }
                        onNavigationChanged(item.title)
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = stringResource(item.title)
                    )
                },
                label = {
                    Text(stringResource(item.title))
                },
                unselectedContentColor = MaterialTheme.colorScheme.onSurface,
                selectedContentColor = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
fun MainContentScreen(
    navController: NavHostController,
    contentPadding: PaddingValues,
    onLogoutClick: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.HOME.route
    ) {
        composable(Screen.HOME.route) { backStackEntry ->
            val viewModel: HomeViewModel = hiltViewModel(backStackEntry)
            HomeScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                )
            ) { productId ->
               navController.navigate("${Screen.PRODUCT.route}/$productId")
            }
        }

        composable(Screen.COUPON.route) { backStackEntry ->
            val viewModel: CouponViewModel = hiltViewModel(backStackEntry)
            CouponScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                )
            )
        }

        composable(Screen.CLUBE.route) {
            ClubeScreen(
                onNavigateToCoupons = {
                    navController.navigate(Screen.COUPON.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onNavigateToExtrato = {
                    navController.navigate(Screen.EXTRATO.route)
                },
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                )
            )
        }

        composable(Screen.EXTRATO.route) {
            ExtratoScreen(
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                )
            )
        }

        composable(Screen.PROFILE.route) { backStackEntry ->
            val viewModel: ProfileViewModel = hiltViewModel(backStackEntry)
            ProfileScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                ),
                onLogoutClick = onLogoutClick
            )
        }

        composable(
            route = "${Screen.PRODUCT.route}/{productId}",
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val viewModel: ProductViewModel = hiltViewModel(backStackEntry)
            ProductScreen(
                viewModel = viewModel,
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding(),
                    bottom = contentPadding.calculateBottomPadding()
                ),
                onCouponGenerated = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LightMainScreenPreview() {
    KingBurguerTheme(dynamicColor = false, darkTheme = false) {
        MainScreen(onLogoutClick = {})
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DarkMainScreenPreview() {
    KingBurguerTheme(dynamicColor = false, darkTheme = true) {
        MainScreen(onLogoutClick = {})
    }
}
