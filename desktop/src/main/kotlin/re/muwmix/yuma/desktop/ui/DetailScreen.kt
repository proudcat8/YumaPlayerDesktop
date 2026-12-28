/*
 * YumaPlayer Desktop (2026) | Modified work by MuwMix / GPL-3.0 License
 */

package re.muwmix.yuma.desktop.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import re.muwmix.yuma.desktop.state.AppController
import re.muwmix.yuma.desktop.state.AppScreen
import re.muwmix.yuma.desktop.state.DetailRoute
import re.muwmix.yuma.desktop.theme.LocalYumaPalette

@Composable
fun DetailScreen(controller: AppController, route: DetailRoute) {
    val state = controller.state
    val palette = LocalYumaPalette.current
    var menuOpen by remember { mutableStateOf(false) }

    val localPlaylist = (route as? DetailRoute.LocalPlaylistDetail)?.let { state.playlist(it.id) }
    val isLocal = route is DetailRoute.LocalPlaylistDetail
    val isSpotify = route is DetailRoute.SpotifyPlaylistDetail
    val typeLabel = when (route) {
        is DetailRoute.LocalPlaylistDetail -> if (localPlaylist?.remote == true) "YOUTUBE MUSIC PLAYLIST" else "PLAYLIST"
        is DetailRoute.YouTubePlaylistDetail -> "PLAYLIST"
        is DetailRoute.AlbumDetail -> "ALBUM"
        is DetailRoute.ArtistDetail -> "ARTIST"
        is DetailRoute.SpotifyPlaylistDetail -> "SPOTIFY PLAYLIST"
    }
    val songs = state.detailSongs

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
    ) {
        item(key = "header") {
            ScreenHeader(
                title = "",
                onBack = { controller.backFromDetail() },
            )
        }
        item(key = "hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                palette.primary.copy(alpha = 0.18f),
                                palette.tertiary.copy(alpha = 0.08f),
                                Color.Transparent,
                            ),
                        ),
                    )
                    .padding(22.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Artwork(
                        url = state.detailThumbnail ?: localPlaylist?.thumbnail,
                        size = 200.dp,
                        shape = RoundedCornerShape(24.dp),
                        iconSize = 64.dp,
                    )
                    androidx.compose.foundation.layout.Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = typeLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.primary,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = state.detailTitle ?: localPlaylist?.title ?: when (route) {
                                is DetailRoute.AlbumDetail -> "Album"
                                is DetailRoute.ArtistDetail -> "Artist"
                                is DetailRoute.SpotifyPlaylistDetail -> route.title ?: "Spotify playlist"
                                is DetailRoute.YouTubePlaylistDetail -> route.title ?: "Playlist"
                                is DetailRoute.LocalPlaylistDetail -> "Playlist"
                            },
                            style = MaterialTheme.typography.displaySmall,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = state.detailSubtitle ?: buildString {
                                append("${songs.size} songs")
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = palette.textSecondary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        localPlaylist?.description?.takeIf { it.isNotBlank() }?.let { desc ->
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textTertiary,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Row(
                            modifier = Modifier.padding(top = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            PlayAllButton(
                                text = "Play all",
                                onClick = {
                                    if (songs.isNotEmpty()) controller.playSongs(songs, 0)
                                    else controller.snackbar("Nothing to play yet")
                                },
                            )
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(palette.surfaceHigh)
                                    .border(1.dp, palette.divider, RoundedCornerShape(50))
                                    .padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                TextButton(
                                    onClick = {
                                        if (songs.isNotEmpty()) controller.playAllShuffled(songs)
                                        else controller.snackbar("Nothing to shuffle yet")
                                    },
                                ) {
                                    Icon(Icons.Rounded.Shuffle, contentDescription = null, tint = palette.textPrimary, modifier = Modifier.width(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text("Shuffle", color = palette.textPrimary)
                                }
                            }
                            if (isSpotify && songs.isNotEmpty()) {
                                SecondaryButton(
                                    text = "Save to library",
                                    icon = Icons.Rounded.Add,
                                    onClick = {
                                        controller.createPlaylist(
                                            title = state.detailTitle ?: "Spotify playlist",
                                            songs = songs,
                                        )
                                    },
                                )
                            }
                            if (isLocal && localPlaylist != null) {
                                if (!localPlaylist.remote) {
                                    SecondaryButton(
                                        text = "Add songs",
                                        icon = Icons.Rounded.Search,
                                        onClick = {
                                            controller.backFromDetail()
                                            controller.openScreen(AppScreen.Search)
                                        },
                                    )
                                }
                                Box {
                                    IconButton(onClick = { menuOpen = true }) {
                                        Icon(Icons.Rounded.MoreVert, contentDescription = "More", tint = palette.textSecondary)
                                    }
                                    DropdownMenu(
                                        expanded = menuOpen,
                                        onDismissRequest = { menuOpen = false },
                                        containerColor = palette.surfaceHigh,
                                    ) {
                                        if (!localPlaylist.remote) {
                                            DropdownMenuItem(
                                                text = { Text("Rename playlist", color = palette.textPrimary) },
                                                leadingIcon = { Icon(Icons.Rounded.Edit, null, tint = palette.textSecondary) },
                                                onClick = {
                                                    menuOpen = false
                                                    state.renamePlaylist = localPlaylist
                                                },
                                            )
                                        }
                                        DropdownMenuItem(
                                            text = { Text(if (localPlaylist.remote) "Remove from Yuma" else "Delete playlist", color = palette.error) },
                                            leadingIcon = { Icon(Icons.Rounded.Delete, null, tint = palette.error) },
                                            onClick = {
                                                menuOpen = false
                                                controller.deletePlaylist(localPlaylist.id)
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (state.detailLoading) {
            item(key = "loading") { LoadingBox(label = "Loading…") }
        } else if (state.detailError != null) {
            item(key = "error") {
                ErrorState(
                    message = state.detailError ?: "Could not load",
                    onRetry = { controller.loadDetail(route) },
                )
            }
        } else if (songs.isEmpty() && state.detailExtra.isEmpty() && state.detailSubtitle != "Loading…") {
            item(key = "empty") {
                EmptyState(
                    icon = Icons.Rounded.MusicNote,
                    title = "Nothing here yet",
                    message = if (isLocal && localPlaylist?.remote == false) {
                        "Search for songs and add them to this playlist."
                    } else {
                        "This collection doesn't have any playable songs on YouTube Music right now."
                    },
                    actionLabel = if (isLocal && localPlaylist?.remote == false) "Find songs" else null,
                    onAction = if (isLocal && localPlaylist?.remote == false) {
                        {
                            controller.backFromDetail()
                            controller.openScreen(AppScreen.Search)
                        }
                    } else null,
                )
            }
        }

        if (songs.isNotEmpty()) {
            item(key = "tracks-label") {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 14.dp, bottom = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (route is DetailRoute.ArtistDetail) "Popular tracks" else "Tracks",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${songs.size} songs",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textTertiary,
                    )
                }
            }
            itemsIndexed(songs, key = { index, song -> "track-$index-${song.id}" }) { index, song ->
                SongRow(
                    song = song,
                    controller = controller,
                    index = index,
                    showAlbum = route !is DetailRoute.AlbumDetail,
                    onClick = { controller.playSongs(songs, index) },
                    onRemove = if (isLocal && localPlaylist != null) {
                        { controller.removeFromPlaylist(localPlaylist.id, song) }
                    } else null,
                )
            }
        }

        if (state.detailExtra.isNotEmpty()) {
            item(key = "extra-label") {
                Text(
                    text = if (route is DetailRoute.ArtistDetail) "More from this artist" else "Other versions",
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 16.dp, bottom = 4.dp),
                )
            }
            item(key = "extra-row") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(state.detailExtra, key = { it.id }) { item ->
                        YTItemCard(item = item, controller = controller, width = 168.dp)
                    }
                }
            }
        }
    }
}
