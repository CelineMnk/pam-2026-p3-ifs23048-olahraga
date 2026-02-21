package org.delcom.pam_p3_ifs23048.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23048.data.Sport
import org.delcom.pam_p3_ifs23048.data.SportData
import org.delcom.pam_p3_ifs23048.helper.RouteHelper
import org.delcom.pam_p3_ifs23048.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23048.ui.components.TopAppBarComponent
import org.delcom.pam_p3_ifs23048.ui.theme.DelcomTheme

@Composable
fun SportScreen(
    navController: NavHostController,
) {

    var sports by remember { mutableStateOf(SportData.sports) }
    var searchQuery by remember { mutableStateOf("") }

    fun onOpen(id: Int) {
        RouteHelper.to(
            navController = navController,
            destination = "sports/$id"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {

        TopAppBarComponent(
            navController = navController,
            title = "Jenis-Jenis Olahraga",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
                sports = SportData.sports.filter {
                    it.name.lowercase().contains(query.lowercase())
                }
            }
        )

        Box(
            modifier = Modifier.weight(1f)
        ) {
            SportUI(
                sports = sports,
                onOpen = ::onOpen
            )
        }

        BottomNavComponent(navController = navController)
    }
}

@Composable
fun SportUI(
    sports: List<Sport>,
    onOpen: (Int) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(sports) { sport ->
            SportItemUI(
                sport = sport,
                onOpen = onOpen
            )
        }
    }

    if (sports.isEmpty()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text(
                text = "Tidak ada data!",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun SportItemUI(
    sport: Sport,
    onOpen: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                onOpen(sport.id)
            },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {

            Image(
                painter = painterResource(id = sport.image),
                contentDescription = sport.name,
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = sport.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = sport.description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSportUI() {
    DelcomTheme {
        SportUI(
            sports = SportData.sports,
            onOpen = {}
        )
    }
}