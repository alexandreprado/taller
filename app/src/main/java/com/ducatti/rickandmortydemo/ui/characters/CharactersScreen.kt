package com.ducatti.rickandmortydemo.ui.characters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bumptech.glide.integration.compose.CrossFade
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.ducatti.rickandmortydemo.data.model.Character

const val CharactersScreenRoute = "characters"

@Composable
fun CharactersScreen(
    viewModel: CharactersViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 24.dp, top = 24.dp, end = 24.dp)
    ) {
        when (uiState) {
            is CharactersViewModel.UiState.Idle -> Unit
            is CharactersViewModel.UiState.Loading -> Loading()
            is CharactersViewModel.UiState.Error -> Error(uiState.message, viewModel::retry)
            is CharactersViewModel.UiState.Success -> Characters(
                characters = uiState.characters,
                isPaging = uiState.isPaging,
                isLastPage = uiState.paginationState is CharactersViewModel.PaginationState.LastPage,
                onEndReached = viewModel::loadMoreCharacters
            )
        }
    }
}

@Composable
fun Characters(
    characters: List<Character>,
    isPaging: Boolean,
    isLastPage: Boolean,
    onEndReached: () -> Unit
) {
    LazyColumn {
        itemsIndexed(
            items = characters,
            key = { idx, character -> characters[idx].id }
        ) { index, character ->
            Character(character)
            Spacer(Modifier.height(16.dp))

            if (index == characters.lastIndex - 1) {
                LaunchedEffect(characters.size) { onEndReached() }
            }
        }

        if (isPaging) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) { CircularProgressIndicator() }
            }
        }

        if (isLastPage) {
            item {
                Text(
                    text = "That's all, folks!",
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun Character(character: Character) {
    Card(
        Modifier
            .fillMaxWidth()
            // For the sake of the short time, adding a hard
            // coded height to make the paging smooth
            .height(300.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = character.name)
            GlideImage(
                model = character.image,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                contentDescription = "Character Image",
                transition = CrossFade,
                contentScale = ContentScale.FillWidth
            )
        }
    }
}

@Composable
fun Loading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun Error(message: String?, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message ?: "Error while fetching characters")
        Button(onClick = onRetry) {
            Text("Tap to Retry")
        }
    }
}
