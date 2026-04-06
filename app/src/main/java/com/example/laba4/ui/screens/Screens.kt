package com.example.laba4.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.laba4.R
import com.example.laba4.data.Category
import com.example.laba4.ui.navigation.DrawerDestination

@Composable
fun DrawerPanel(
    drawerDestinations: List<DrawerDestination>,
    categories: List<Category>,
    selectedRoute: String?,
    selectedCategoryId: String?,
    onNavigate: (String) -> Unit,
    onCategoryClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = stringResource(id = R.string.city_name),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(8.dp)
        )
        drawerDestinations.forEach { item ->
            NavigationDrawerItem(
                label = { Text(stringResource(item.titleRes)) },
                selected = selectedRoute == item.route,
                onClick = { onNavigate(item.route) },
                icon = { Icon(item.icon, contentDescription = null) },
                colors = NavigationDrawerItemDefaults.colors()
            )
        }
        Text(
            text = stringResource(id = R.string.categories_title),
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(start = 8.dp, top = 12.dp, bottom = 4.dp)
        )
        categories.forEach { category ->
            NavigationDrawerItem(
                label = { Text(stringResource(category.titleRes)) },
                selected = selectedCategoryId == category.id,
                onClick = { onCategoryClick(category.id) },
                icon = { Icon(category.icon, contentDescription = null) },
                colors = NavigationDrawerItemDefaults.colors()
            )
        }
    }
}

@Composable
fun HomeScreen(
    categories: List<Category>,
    onOpenCategory: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = stringResource(id = R.string.home_subtitle),
                style = MaterialTheme.typography.titleMedium
            )
        }
        items(categories) { category ->
            CategoryCard(category = category, onClick = { onOpenCategory(category.id) })
        }
    }
}

@Composable
fun CategoriesScreen(
    categories: List<Category>,
    onCategoryClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = stringResource(id = R.string.categories_subtitle),
                style = MaterialTheme.typography.titleMedium
            )
        }
        items(categories) { category ->
            CategoryCard(category = category, onClick = { onCategoryClick(category.id) })
        }
    }
}

@Composable
private fun CategoryCard(category: Category, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = null,
                modifier = Modifier.padding(end = 16.dp)
            )
            Text(
                text = stringResource(id = category.titleRes),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun RecommendationListScreen(
    category: Category,
    onPlaceClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = stringResource(id = category.titleRes),
                style = MaterialTheme.typography.titleLarge
            )
        }
        items(category.places) { place ->
            ListItem(
                headlineContent = { Text(stringResource(id = place.nameRes)) },
                supportingContent = { Text(stringResource(id = place.descriptionRes)) },
                leadingContent = { Icon(place.icon, contentDescription = null) },
                modifier = Modifier.clickable { onPlaceClick(place.id) }
            )
        }
    }
}

@Composable
fun PlaceDetailsScreen(category: Category, placeId: String) {
    val place = category.places.firstOrNull { it.id == placeId }
    if (place == null) {
        NotFoundScreen()
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(id = R.string.place_details_title),
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = stringResource(id = category.titleRes),
            style = MaterialTheme.typography.labelLarge
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = place.icon,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = stringResource(id = place.nameRes),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
                Text(
                    text = stringResource(id = place.descriptionRes),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
    }
}

@Composable
fun AboutScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = stringResource(id = R.string.about_text),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun SettingsScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = stringResource(id = R.string.settings_stub),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun NotFoundScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = stringResource(id = R.string.not_found))
    }
}
