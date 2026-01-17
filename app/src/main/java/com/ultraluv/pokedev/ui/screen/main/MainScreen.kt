@file:Suppress("DEPRECATION")

package com.ultraluv.pokedev.ui.screen.main

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.ultraluv.pokedev.ui.item.cardinfo.item.ItemCardInfoContainerAndFilter
import com.ultraluv.pokedev.ui.item.cardinfo.pokemon.PokemonCardInfoContainerAndFilter
import com.ultraluv.pokedev.ui.screen.box.BoxScreen
import com.ultraluv.pokedev.ui.screen.home.recent.RecentScreen
import com.ultraluv.pokedev.ui.screen.home.berry.BerryListScreen
import com.ultraluv.pokedev.ui.screen.home.item.ItemListScreen
import com.ultraluv.pokedev.ui.screen.home.pokemon.PokemonListScreen
import com.ultraluv.pokedev.ui.screen.localLink.LocalLinkScreen
import com.ultraluv.pokedev.ui.screen.home.search.SearchScreen
import com.ultraluv.pokedev.ui.screen.settings.config.SettingsScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.ui.item.cardinfo.move.MoveCardInfoContainerAndFilter
import com.ultraluv.pokedev.ui.screen.home.move.MoveListScreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun MainScreen() {
    val rootNavController = rememberNavController()
    val innerNavController = rememberNavController()

    val scope = rememberCoroutineScope()

    var selectedTab by remember { mutableIntStateOf(ScreenLists.HomeScreen.value) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val haptic = LocalHapticFeedback.current

    AnimatedNavHost(
        navController = rootNavController,
        startDestination = Route.RootRoute.route,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        animatedComposableRoot(Route.RootRoute.route) {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(
                        modifier = Modifier
                            .fillMaxWidth(0.5f)
                    ) {
                        homeSubScreenItems.forEach { homeSubScreenItem ->
                            NavigationDrawerItem(
                                icon = {
                                    Icon(
                                        imageVector = ImageVector.vectorResource(id = homeSubScreenItem.icon),
                                        contentDescription = stringResource(homeSubScreenItem.screenName),
                                        modifier = Modifier.size(24.dp),
                                        tint = MaterialTheme.colorScheme.onBackground
                                    )
                                },
                                label = { Text(stringResource(homeSubScreenItem.screenName)) },
                                selected = false,
                                onClick = {
                                    haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                                    innerNavController.safeNavigate(
                                        homeSubScreenItem.route,
                                        scope,
                                        drawerState
                                    )
                                }
                            )
                        }
                        Column {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                            )
                            IconButton(
                                onClick = {
                                    // Todo
                                }
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(id = R.drawable.system_mode_24dp),
                                    contentDescription = "model",
                                    modifier = Modifier.size(24.dp),
                                    tint = MaterialTheme.colorScheme.onBackground,
                                )
                            }
                        }
                    }
                }
            ) {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(stringResource(R.string.app_name))
                            },
                            navigationIcon = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(ImageVector.vectorResource(id = R.drawable.menu_24dp), contentDescription = "Menu")
                                }
                            },
                            actions = {
                                IconButton(onClick = { rootNavController.navigate(Route.SettingRoute.route) }) {
                                    Icon(ImageVector.vectorResource(id = R.drawable.settings_24dp), contentDescription = "Settings")
                                }
                            },
                            colors = TopAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                                scrolledContainerColor = MaterialTheme.colorScheme.onBackground,
                                navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                                titleContentColor = MaterialTheme.colorScheme.onBackground,
                                actionIconContentColor = MaterialTheme.colorScheme.onBackground
                            )
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            bottomScreenItems.forEach { screen ->
                                NavigationBarItem(
                                    icon = {
                                        Icon(
                                            imageVector = ImageVector.vectorResource(id = screen.icon),
                                            contentDescription = stringResource(screen.screenName)
                                        )
                                    },
                                    label = { Text(stringResource(screen.screenName)) },
                                    selected = selectedTab == screen.value,
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                                        if (selectedTab != screen.value) {
                                            selectedTab = screen.value
                                        }
                                    }
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.large)
                ) { innerPadding ->
                    AnimatedContent(
                        targetState = selectedTab,
                        modifier = Modifier.padding(paddingValues = innerPadding),
                        transitionSpec = {
                            val fromIndex =
                                bottomScreenItems.indexOfFirst { it.value == initialState }
                            val toIndex = bottomScreenItems.indexOfFirst { it.value == targetState }
                            val isForward = toIndex > fromIndex
                            slideInHorizontally { if (isForward) it else -it } with
                                    slideOutHorizontally { if (isForward) -it else it }
                        }
                    ) { tab ->
                        when (tab) {
                            ScreenLists.HomeScreen.value -> {
                                AnimatedNavHost(
                                    navController = innerNavController,
                                    startDestination = ScreenLists.HomeSubScreenRecent.route
                                ) {
                                    animatedComposable(ScreenLists.HomeSubScreenRecent.route) {
                                        RecentScreen()
                                    }
                                    animatedComposable(ScreenLists.HomeSubScreenSearch.route) {
                                        SearchScreen(
                                            onPokemonClick = { id ->
                                                innerNavController.navigate("PokemonDetail/${id}")
                                            },
                                            onItemClick = { id ->
                                                innerNavController.navigate("ItemDetail/${id}")
                                            },
                                            onMoveClick = { id ->
                                                innerNavController.navigate("MoveDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable(ScreenLists.HomeSubScreenPokemon.route) {
                                        PokemonListScreen(
                                            onPokemonClick = { id ->
                                                innerNavController.navigate("PokemonDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable(ScreenLists.HomeSubScreenBerry.route) {
                                        BerryListScreen(
                                            onBerryClick = { id ->
                                                innerNavController.navigate("ItemDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable(ScreenLists.HomeSubScreenItem.route) {
                                        ItemListScreen(
                                            onItemClick = { id ->
                                                innerNavController.navigate("ItemDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable(ScreenLists.HomeSubScreenMove.route) {
                                        MoveListScreen(
                                            onMoveClick = { id ->
                                                innerNavController.navigate("MoveDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable("PokemonDetail/{id}") { backStackEntry ->
                                        val id = backStackEntry.arguments?.getString("id")
                                            ?: return@animatedComposable
                                        PokemonCardInfoContainerAndFilter(
                                            id,
                                            onPokemonClick = { id ->
                                                innerNavController.navigate("PokemonDetail/${id}")
                                            },
                                            onMoveToggle = { id ->
                                                innerNavController.navigate("MoveDetail/${id}")
                                            }
                                        )
                                    }
                                    animatedComposable("ItemDetail/{id}") { backStackEntry ->
                                        val id = backStackEntry.arguments?.getString("id")
                                            ?: return@animatedComposable
                                        ItemCardInfoContainerAndFilter(id)
                                    }
                                    animatedComposable("MoveDetail/{id}") { backStackEntry ->
                                        val id = backStackEntry.arguments?.getString("id")
                                            ?: return@animatedComposable
                                        MoveCardInfoContainerAndFilter(id)
                                    }
                                }
                            }

                            ScreenLists.BoxScreen.value -> BoxScreen()
                            ScreenLists.LocalLinkScreen.value -> LocalLinkScreen()
                        }
                    }
                }
            }
        }

        animatedComposableRoot(Route.SettingRoute.route) {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text("Settings") },
                        navigationIcon = {
                            IconButton(onClick = { rootNavController.popBackStack() }) {
                                Icon(ImageVector.vectorResource(id = R.drawable.arrow_back_24dp), contentDescription = "Back")
                            }
                        },
                        colors = TopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            scrolledContainerColor = MaterialTheme.colorScheme.onBackground,
                            navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                            titleContentColor = MaterialTheme.colorScheme.onBackground,
                            actionIconContentColor = MaterialTheme.colorScheme.onBackground
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large),
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    SettingsScreen()
                }
            }
        }
    }
}

private fun NavHostController.safeNavigate(
    route: String,
    scope: CoroutineScope,
    drawerState: DrawerState
) {
    this.navigate(route) {
        launchSingleTop = true
        restoreState = true
        popUpTo(this@safeNavigate.graph.startDestinationId) {
            saveState = true
        }
    }
    scope.launch { drawerState.close() }
}

@OptIn(ExperimentalAnimationApi::class)
fun NavGraphBuilder.animatedComposable(
    route: String,
    content: @Composable (NavBackStackEntry) -> Unit
) {
    val duration = 700
    composable(
        route = route,
        enterTransition = { slideInHorizontally { it } + fadeIn(tween(duration)) },
        exitTransition = { slideOutHorizontally { -it } + fadeOut(tween(duration)) },
        popEnterTransition = { slideInHorizontally { -it } + fadeIn(tween(duration)) },
        popExitTransition = { slideOutHorizontally { it } + fadeOut(tween(duration)) }
    ) { backStackEntry ->
        content(backStackEntry)
    }
}

@OptIn(ExperimentalAnimationApi::class)
fun NavGraphBuilder.animatedComposableRoot(
    route: String,
    content: @Composable (NavBackStackEntry) -> Unit
) {
    val duration = 700
    val easing = FastOutSlowInEasing

    composable(
        route = route,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(
                    easing = easing,
                    delayMillis = 150
                )
            ) + fadeIn(
                animationSpec = tween(
                    duration,
                    easing = easing,
                    delayMillis = 300
                )
            ) + scaleIn(
                initialScale = 0.9f,
                animationSpec = tween(duration, easing = easing)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(
                    easing = easing,
                    delayMillis = 150
                )
            ) + fadeOut(
                animationSpec = tween(
                    duration,
                    easing = easing,
                    delayMillis = 300
                )
            ) + scaleOut(
                targetScale = 0.9f,
                animationSpec = tween(duration, easing = easing)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(
                    easing = easing,
                    delayMillis = 150
                )
            ) + fadeIn(
                animationSpec = tween(
                    duration,
                    easing = easing,
                    delayMillis = 300
                )
            ) + scaleIn(
                initialScale = 0.9f,
                animationSpec = tween(duration, easing = easing)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(
                    easing = easing,
                    delayMillis = 150
                )
            ) + fadeOut(
                animationSpec = tween(
                    duration,
                    easing = easing,
                    delayMillis = 300
                )
            ) + scaleOut(
                targetScale = 0.9f,
                animationSpec = tween(duration, easing = easing)
            )
        }
    ) { backStackEntry ->
        content(backStackEntry)
    }
}
