package com.example.playlistmaker.android.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.playlistmaker.android.R
import com.example.playlistmaker.android.domain.model.Track

@Composable
fun DetailsScreen(track: Track, onBackClick: () -> Unit) {
    Column(
        Modifier.fillMaxSize().safeDrawingPadding()
            .padding(horizontal = dimensionResource(R.dimen.search_content_padding))
    ) {
        IconButton(onClick = onBackClick) {
            Icon(painterResource(R.drawable.ic_arrow_back), stringResource(R.string.go_back))
        }
        Text(track.trackName)
    }
}
