package com.example.laba4.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.TheaterComedy
import com.example.laba4.R

val cityCategories = listOf(
    Category(
        id = "coffee",
        titleRes = R.string.category_coffee,
        icon = Icons.Default.Coffee,
        places = listOf(
            Recommendation("coffee_1", R.string.coffee_1_name, R.string.coffee_1_desc, Icons.Default.Coffee),
            Recommendation("coffee_2", R.string.coffee_2_name, R.string.coffee_2_desc, Icons.Default.Coffee),
            Recommendation("coffee_3", R.string.coffee_3_name, R.string.coffee_3_desc, Icons.Default.Coffee),
            Recommendation("coffee_4", R.string.coffee_4_name, R.string.coffee_4_desc, Icons.Default.Coffee),
            Recommendation("coffee_5", R.string.coffee_5_name, R.string.coffee_5_desc, Icons.Default.Coffee)
        )
    ),
    Category(
        id = "restaurants",
        titleRes = R.string.category_restaurants,
        icon = Icons.Default.Fastfood,
        places = listOf(
            Recommendation("rest_1", R.string.rest_1_name, R.string.rest_1_desc, Icons.Default.Fastfood),
            Recommendation("rest_2", R.string.rest_2_name, R.string.rest_2_desc, Icons.Default.Fastfood),
            Recommendation("rest_3", R.string.rest_3_name, R.string.rest_3_desc, Icons.Default.Fastfood),
            Recommendation("rest_4", R.string.rest_4_name, R.string.rest_4_desc, Icons.Default.Fastfood),
            Recommendation("rest_5", R.string.rest_5_name, R.string.rest_5_desc, Icons.Default.Fastfood)
        )
    ),
    Category(
        id = "kids",
        titleRes = R.string.category_kids,
        icon = Icons.Default.SportsEsports,
        places = listOf(
            Recommendation("kids_1", R.string.kids_1_name, R.string.kids_1_desc, Icons.Default.SportsEsports),
            Recommendation("kids_2", R.string.kids_2_name, R.string.kids_2_desc, Icons.Default.SportsEsports),
            Recommendation("kids_3", R.string.kids_3_name, R.string.kids_3_desc, Icons.Default.SportsEsports),
            Recommendation("kids_4", R.string.kids_4_name, R.string.kids_4_desc, Icons.Default.TheaterComedy),
            Recommendation("kids_5", R.string.kids_5_name, R.string.kids_5_desc, Icons.Default.SportsEsports)
        )
    ),
    Category(
        id = "parks",
        titleRes = R.string.category_parks,
        icon = Icons.Default.Park,
        places = listOf(
            Recommendation("park_1", R.string.park_1_name, R.string.park_1_desc, Icons.Default.Park),
            Recommendation("park_2", R.string.park_2_name, R.string.park_2_desc, Icons.Default.Park),
            Recommendation("park_3", R.string.park_3_name, R.string.park_3_desc, Icons.Default.LocationOn),
            Recommendation("park_4", R.string.park_4_name, R.string.park_4_desc, Icons.Default.Park),
            Recommendation("park_5", R.string.park_5_name, R.string.park_5_desc, Icons.Default.Park)
        )
    ),
    Category(
        id = "malls",
        titleRes = R.string.category_malls,
        icon = Icons.Default.ShoppingBag,
        places = listOf(
            Recommendation("mall_1", R.string.mall_1_name, R.string.mall_1_desc, Icons.Default.ShoppingBag),
            Recommendation("mall_2", R.string.mall_2_name, R.string.mall_2_desc, Icons.Default.ShoppingBag),
            Recommendation("mall_3", R.string.mall_3_name, R.string.mall_3_desc, Icons.Default.ShoppingBag),
            Recommendation("mall_4", R.string.mall_4_name, R.string.mall_4_desc, Icons.Default.ShoppingBag),
            Recommendation("mall_5", R.string.mall_5_name, R.string.mall_5_desc, Icons.Default.ShoppingBag)
        )
    )
)
