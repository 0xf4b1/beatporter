package com.tiefensuche.beatporter.services

import com.tiefensuche.beatport.api.Track
import com.tiefensuche.tidal.api.TidalApi
import java.util.*

class Tidal(val prop: Properties) {

    val api = TidalApi(
        TidalApi.Session(
            prop.getProperty("tidal.clientId"),
            prop.getProperty("tidal.clientSecret"),
            ::callback
        ))

    init {
        if (!prop.containsKey("tidal.userId") || !prop.containsKey("tidal.countryCode") ||
            !prop.containsKey("tidal.accessToken") || !prop.containsKey("tidal.refreshToken")
        ) {
            println(api.auth())
            do {
                Thread.sleep(5000)
            } while (!api.getAccessToken())
        } else {
            api.session.setAuth(
                prop.getProperty("tidal.userId").toLong(), prop.getProperty("tidal.countryCode"),
                prop.getProperty("tidal.accessToken"),
                prop.getProperty("tidal.refreshToken")
            )
        }
    }

    private fun callback(session: TidalApi.Session) {
        prop.setProperty("tidal.userId", session.userId.toString())
        prop.setProperty("tidal.countryCode", session.countryCode)
        prop.setProperty("tidal.accessToken", session.accessToken)
        prop.setProperty("tidal.refreshToken", session.refreshToken)
    }

    fun createPlaylist(name: String, tracks: List<Track>) {
        val playlist = api.createPlaylist(name)
        val ids = mutableListOf<Long>()
        for (track in tracks) {
            val results = api.query("${track.artist} - ${track.title}", false)
            for (result in results) {
                println("Beatport: ${track.artist} - ${track.title} -> Tidal: ${result.artist} - ${result.title}")
                ids.add(result.id)
                break
            }
        }
        api.playlistAdd(playlist!!.uuid, playlist.etag!!, ids)
    }
}