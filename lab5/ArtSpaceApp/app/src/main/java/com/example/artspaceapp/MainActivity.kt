package com.example.artspaceapp

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme

private const val ARTWORK_COUNT = 4

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                ArtSpaceApp()
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    var artworkIndex by rememberSaveable { mutableStateOf(0) }

    val artwork = when (artworkIndex) {
        0 -> Artwork(
            imageRes = R.drawable.artwork_mountains,
            titleRes = R.string.artwork_title_mountains,
            artistRes = R.string.artwork_artist_mountains,
            year = "1890"
        )
        1 -> Artwork(
            imageRes = R.drawable.artwork_sunset,
            titleRes = R.string.artwork_title_sunset,
            artistRes = R.string.artwork_artist_sunset,
            year = "1908"
        )
        2 -> Artwork(
            imageRes = R.drawable.artwork_city,
            titleRes = R.string.artwork_title_city,
            artistRes = R.string.artwork_artist_city,
            year = "1924"
        )
        else -> Artwork(
            imageRes = R.drawable.artwork_forest,
            titleRes = R.string.artwork_title_forest,
            artistRes = R.string.artwork_artist_forest,
            year = "1936"
        )
    }

    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(modifier = Modifier.fillMaxSize()) {
        if (isLandscape) {
            ArtSpaceLandscape(
                artwork = artwork,
                onPreviousClick = {
                    artworkIndex = if (artworkIndex == 0) ARTWORK_COUNT - 1 else artworkIndex - 1
                },
                onNextClick = {
                    artworkIndex = if (artworkIndex == ARTWORK_COUNT - 1) 0 else artworkIndex + 1
                }
            )
        } else {
            ArtSpacePortrait(
                artwork = artwork,
                onPreviousClick = {
                    artworkIndex = if (artworkIndex == 0) ARTWORK_COUNT - 1 else artworkIndex - 1
                },
                onNextClick = {
                    artworkIndex = if (artworkIndex == ARTWORK_COUNT - 1) 0 else artworkIndex + 1
                }
            )
        }
    }
}

@Composable
private fun ArtSpacePortrait(
    artwork: Artwork,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(maxWidth = 420.dp)
                .aspectRatio(0.78f)
        )
        Spacer(modifier = Modifier.height(28.dp))
        ArtworkInfo(
            artwork = artwork,
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(maxWidth = 360.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        NavigationButtons(
            onPreviousClick = onPreviousClick,
            onNextClick = onNextClick,
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(maxWidth = 420.dp)
        )
    }
}

@Composable
private fun ArtSpaceLandscape(
    artwork: Artwork,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        ArtworkImage(
            artwork = artwork,
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )
        Spacer(modifier = Modifier.width(24.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ArtworkInfo(
                artwork = artwork,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))
            NavigationButtons(
                onPreviousClick = onPreviousClick,
                onNextClick = onNextClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun ArtworkImage(
    artwork: Artwork,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(artwork.imageRes),
                contentDescription = stringResource(artwork.titleRes),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun ArtworkInfo(
    artwork: Artwork,
    modifier: Modifier = Modifier
) {
    val artist = stringResource(artwork.artistRes)

    Card(
        modifier = modifier,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(artwork.titleRes),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$artist (${artwork.year})",
                style = MaterialTheme.typography.titleMedium,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun NavigationButtons(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onPreviousClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = stringResource(R.string.previous))
        }
        OutlinedButton(
            onClick = onNextClick,
            modifier = Modifier.weight(1f)
        ) {
            Text(text = stringResource(R.string.next))
        }
    }
}

private data class Artwork(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val artistRes: Int,
    val year: String
)

@Preview(showBackground = true)
@Composable
fun ArtSpacePortraitPreview() {
    ArtSpaceAppTheme {
        ArtSpaceApp()
    }
}

@Preview(showBackground = true, widthDp = 820, heightDp = 390)
@Composable
fun ArtSpaceLandscapePreview() {
    ArtSpaceAppTheme {
        ArtSpaceApp()
    }
}
