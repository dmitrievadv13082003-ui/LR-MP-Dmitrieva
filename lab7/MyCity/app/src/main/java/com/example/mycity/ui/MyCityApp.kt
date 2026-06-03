package com.example.mycity.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mycity.R
import com.example.mycity.data.CityCategory
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.data.Place

enum class MyCityScreen(@StringRes val titleRes: Int) {
    Home(R.string.home_title),
    Category(R.string.choose_category),
    Details(R.string.details_title)
}

private const val CATEGORY_ROUTE = "category"
private const val CATEGORY_ARG = "category"
private const val PLACE_ROUTE = "place"
private const val PLACE_ARG = "placeId"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    navController: NavHostController = rememberNavController(),
    viewModel: MyCityViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val route = backStackEntry?.destination?.route.orEmpty()
    val canNavigateBack = navController.previousBackStackEntry != null

    val title = when {
        route.startsWith(CATEGORY_ROUTE) -> stringResource(uiState.selectedCategory.titleRes)
        route.startsWith(PLACE_ROUTE) -> uiState.selectedPlace?.let { stringResource(it.nameRes) }
            ?: stringResource(R.string.details_title)
        else -> stringResource(R.string.home_title)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (canNavigateBack) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.Filled.ArrowBack,
                                contentDescription = stringResource(R.string.back_button)
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MyCityScreen.Home.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MyCityScreen.Home.name) {
                HomeScreen(
                    selectedCategory = uiState.selectedCategory,
                    onCategoryClick = { category ->
                        viewModel.selectCategory(category)
                        navController.navigate("$CATEGORY_ROUTE/${category.name}")
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(
                route = "$CATEGORY_ROUTE/{$CATEGORY_ARG}",
                arguments = listOf(navArgument(CATEGORY_ARG) { type = NavType.StringType })
            ) { entry ->
                val category = CityCategory.valueOf(
                    entry.arguments?.getString(CATEGORY_ARG) ?: CityCategory.Restaurants.name
                )
                LaunchedEffect(category) { viewModel.selectCategory(category) }
                CategoryScreen(
                    category = category,
                    selectedPlace = uiState.selectedPlace,
                    onPlaceClick = { place, showSeparateDetails ->
                        viewModel.selectPlace(place)
                        if (showSeparateDetails) {
                            navController.navigate("$PLACE_ROUTE/${place.id}")
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
            composable(
                route = "$PLACE_ROUTE/{$PLACE_ARG}",
                arguments = listOf(navArgument(PLACE_ARG) { type = NavType.IntType })
            ) { entry ->
                val placeId = entry.arguments?.getInt(PLACE_ARG)
                    ?: LocalPlacesDataProvider.places.first().id
                LaunchedEffect(placeId) { viewModel.selectPlaceById(placeId) }
                val place = uiState.selectedPlace ?: LocalPlacesDataProvider.placeById(placeId)
                PlaceDetailScreen(
                    place = place,
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun HomeScreen(
    selectedCategory: CityCategory,
    onCategoryClick: (CityCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.padding(16.dp)) {
        val categories = LocalPlacesDataProvider.categories
        val isExpanded = maxWidth >= 840.dp
        val columns = if (maxWidth >= 600.dp) 2 else 1

        if (isExpanded) {
            Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                NavigationRail {
                    categories.forEach { category ->
                        NavigationRailItem(
                            selected = category == selectedCategory,
                            onClick = { onCategoryClick(category) },
                            icon = { Text(stringResource(category.titleRes).take(1)) },
                            label = { Text(stringResource(category.titleRes)) }
                        )
                    }
                }
                HomeCategoryGrid(
                    categories = categories,
                    columns = 2,
                    onCategoryClick = onCategoryClick,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(
                    text = stringResource(R.string.home_subtitle),
                    style = MaterialTheme.typography.bodyLarge
                )
                HomeCategoryGrid(
                    categories = categories,
                    columns = columns,
                    onCategoryClick = onCategoryClick,
                    modifier = Modifier.weight(1f)
                )
                NavigationBar {
                    categories.forEach { category ->
                        NavigationBarItem(
                            selected = category == selectedCategory,
                            onClick = { onCategoryClick(category) },
                            icon = { Text(stringResource(category.titleRes).take(1)) },
                            label = { Text(stringResource(category.titleRes), maxLines = 1) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeCategoryGrid(
    categories: List<CityCategory>,
    columns: Int,
    onCategoryClick: (CityCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier,
        contentPadding = PaddingValues(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            CategoryCard(
                category = category,
                placesCount = LocalPlacesDataProvider.placesFor(category).size,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
private fun CategoryCard(
    category: CityCategory,
    placesCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(category.titleRes),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(category.descriptionRes),
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(R.string.places_count, placesCount),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun CategoryScreen(
    category: CityCategory,
    selectedPlace: Place?,
    onPlaceClick: (Place, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.padding(16.dp)) {
        val places = LocalPlacesDataProvider.placesFor(category)
        val isExpanded = maxWidth >= 840.dp
        val activePlace = selectedPlace?.takeIf { it.category == category } ?: places.first()

        if (isExpanded) {
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                PlaceList(
                    places = places,
                    selectedPlace = activePlace,
                    onPlaceClick = { onPlaceClick(it, false) },
                    modifier = Modifier.weight(0.38f)
                )
                PlaceDetailScreen(
                    place = activePlace,
                    modifier = Modifier
                        .weight(0.62f)
                        .verticalScroll(rememberScrollState())
                )
            }
        } else {
            PlaceList(
                places = places,
                selectedPlace = null,
                onPlaceClick = { onPlaceClick(it, true) },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun PlaceList(
    places: List<Place>,
    selectedPlace: Place?,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(places, key = { it.id }) { place ->
            PlaceListItem(
                place = place,
                selected = selectedPlace?.id == place.id,
                onClick = { onPlaceClick(place) }
            )
        }
    }
}

@Composable
private fun PlaceListItem(
    place: Place,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(place.imageRes),
                contentDescription = stringResource(place.nameRes),
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(place.nameRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(place.shortDescriptionRes),
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(place.addressRes),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun PlaceDetailScreen(
    place: Place,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(place.imageRes),
            contentDescription = stringResource(place.nameRes),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )
        Text(
            text = stringResource(place.nameRes),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        InfoBlock(
            title = stringResource(R.string.address_label),
            text = stringResource(place.addressRes)
        )
        InfoBlock(
            title = stringResource(R.string.recommendation_label),
            text = stringResource(place.descriptionRes)
        )
    }
}

@Composable
private fun InfoBlock(
    title: String,
    text: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(text = text, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
