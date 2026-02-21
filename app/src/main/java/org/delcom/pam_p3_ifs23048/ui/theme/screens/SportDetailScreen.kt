package org.delcom.pam_p3_ifs23048.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23048.data.Sport
import org.delcom.pam_p3_ifs23048.data.SportData
import org.delcom.pam_p3_ifs23048.helper.RouteHelper
import org.delcom.pam_p3_ifs23048.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23048.ui.components.LoadingUI
import org.delcom.pam_p3_ifs23048.ui.components.TopAppBarComponent
import org.delcom.pam_p3_ifs23048.ui.theme.DelcomTheme

@Composable
fun SportDetailScreen(
    navController: NavHostController,
    id: Int
) {

    var sport by remember { mutableStateOf<Sport?>(null) }

    LaunchedEffect(Unit) {
        sport = SportData.sports.find { it.id == id }
        if (sport == null) {
            RouteHelper.back(navController)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {

        if (sport != null) {

            TopAppBarComponent(
                navController = navController,
                title = sport!!.name,
                showBackButton = true
            )

            Box(
                modifier = Modifier.weight(1f)
            ) {
                SportDetailUI(sport = sport!!)
            }

            BottomNavComponent(navController = navController)

        } else {
            LoadingUI()
        }
    }
}

@Composable
fun SportDetailUI(
    sport: Sport
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Image(
            painter = painterResource(id = sport.image),
            contentDescription = sport.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = sport.name,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text(
                    text = "Deskripsi",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Text(
                    text = sport.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSportDetailUI() {
    DelcomTheme {
        SportDetailUI(
            sport = SportData.sports[0]
        )
    }
}