package com.tiefensuche.beatporter.services

import io.github.tiefensuche.spotify.api.SpotifyApi
import io.github.tiefensuche.spotify.api.Track

class Spotify {

    val api = SpotifyApi()

    init {
        api.token = "Bearer <TOKEN>"
    }

    fun getReleaseRadar(): List<Track> {
        for (category in api.getBrowseCategories(true)) {
            if (category.name == "New Releases") {
                for (playlist in api.getCategoryPlaylists(category.id, true)) {
                    if (playlist.title == "Release Radar") {
                        val res = api.getPlaylist(playlist.id, true).toMutableList()
                        do {
                            val next = api.getPlaylist(playlist.id, false)
                            res.addAll(next)
                        } while (next.isNotEmpty())
                        return res
                    }
                }
            }
        }
        return emptyList()
    }
}