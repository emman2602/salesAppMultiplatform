package org.aledul.com.shared.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.aledul.com.shared.presentation.customer.create.CreateCustomerRoute
import org.aledul.com.shared.presentation.customer.create.CreateCustomerViewModel
import org.aledul.com.shared.presentation.customer.list.ListCustomerRoute
import org.aledul.com.shared.presentation.customer.list.ListCustomerViewModel
import org.aledul.com.shared.presentation.product.create.CreateProductRoute
import org.aledul.com.shared.presentation.product.create.CreateProductViewModel
import org.aledul.com.shared.presentation.product.list.ListProductRoute
import org.aledul.com.shared.presentation.product.list.ListProductViewModel
import org.koin.compose.koinInject

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Products : BottomNavItem(
        route = Routes.PRODUCT_LIST,
        title = "Productos",
        icon = Icons.Default.ShoppingCart
    )

    data object Customers : BottomNavItem(
        route = Routes.CUSTOMER_LIST,
        title = "Clientes",
        icon = Icons.Default.Person
    )
}

object Routes {
    const val PRODUCT_LIST = "product_list"
    const val CREATE_PRODUCT = "create_product"

    const val CUSTOMER_LIST = "customer_list"
    const val CREATE_CUSTOMER = "create_customer"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val bottomItems = listOf(
        BottomNavItem.Products,
        BottomNavItem.Customers
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                bottomItems.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = {
                            Text(item.title)
                        },
                        selected = currentDestination
                            ?.hierarchy
                            ?.any { destination -> destination.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(Routes.PRODUCT_LIST) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Routes.PRODUCT_LIST,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.PRODUCT_LIST) {
                val viewModel = koinInject<ListProductViewModel>()

                ListProductRoute(
                    viewModel = viewModel,
                    onNavigateToCreate = {
                        navController.navigate(Routes.CREATE_PRODUCT)
                    }
                )
            }

            composable(Routes.CREATE_PRODUCT) {
                val viewModel = koinInject<CreateProductViewModel>()

                CreateProductRoute(
                    viewModel = viewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Routes.CUSTOMER_LIST) {
                val viewModel = koinInject<ListCustomerViewModel>()

                ListCustomerRoute(
                    viewModel = viewModel,
                    onNavigateToCreate = {
                        navController.navigate(Routes.CREATE_CUSTOMER)
                    }
                )
            }

            composable(Routes.CREATE_CUSTOMER) {
                val viewModel = koinInject<CreateCustomerViewModel>()

                CreateCustomerRoute(
                    viewModel = viewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}