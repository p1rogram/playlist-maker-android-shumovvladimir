package com.example.playlistmaker.android.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.playlistmaker.android.R
import com.example.playlistmaker.android.domain.model.Track
import com.example.playlistmaker.android.ui.view_model.SearchState

@Composable
internal fun SearchResults(state: SearchState, onTrackClick: (Track) -> Unit) {
    when (state) {
        SearchState.Initial -> Unit
        SearchState.Searching -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = colorResource(R.color.search_accent))
        }
        is SearchState.Success -> if (state.foundList.isEmpty()) {
            InformerState(R.string.no_tracks_found)
        } else {
            LazyColumn {
                items(state.foundList, key = { it.id }) { track ->
                    TrackListItem(track, onClick = { onTrackClick(track) })
                }
            }
        }
        SearchState.Fail -> InformerState(R.string.track_search_failed)
    }
}

@Composable
private fun InformerState(message: Int) {
    Box(
        Modifier.fillMaxSize().padding(dimensionResource(R.dimen.search_content_padding)),
        contentAlignment = Alignment.Center,
    ) {
        Text(stringResource(message), color = colorResource(R.color.search_text))
    }
}

@Composable
private fun TrackListItem(track: Track, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(
            horizontal = dimensionResource(R.dimen.search_content_padding),
            vertical = dimensionResource(R.dimen.search_track_vertical_padding),
        ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.search_track_gap)),
    ) {
        Box(
            modifier = Modifier.size(dimensionResource(R.dimen.search_track_artwork_size))
                .background(
                    colorResource(R.color.search_surface),
                    RoundedCornerShape(dimensionResource(R.dimen.search_track_artwork_radius)),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painterResource(R.drawable.ic_music),
                contentDescription = null,
                tint = colorResource(R.color.search_hint),
                modifier = Modifier.size(dimensionResource(R.dimen.search_track_placeholder_size)),
            )
        }
        Column(Modifier.weight(1f)) {
            Text(
                text = track.trackName,
                color = colorResource(R.color.search_text),
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(R.string.track_artist_duration, track.artistName, track.trackTime),
                color = colorResource(R.color.search_secondary_text),
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            painterResource(R.drawable.ic_arrow_right),
            contentDescription = null,
            tint = colorResource(R.color.search_hint),
            modifier = Modifier.size(dimensionResource(R.dimen.search_track_chevron_size)),
        )
    }
}
