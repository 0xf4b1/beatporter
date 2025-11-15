package com.tiefensuche.beatporter

import com.tiefensuche.beatport.api.Track
import com.tiefensuche.beatporter.services.Beatport
import com.tiefensuche.beatporter.services.Spotify
import com.tiefensuche.beatporter.services.Tidal
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.*
import kotlin.collections.HashMap

fun main() {

    Config.readConfig()
    Runtime.getRuntime().addShutdownHook(object : Thread() {
        override fun run() {
            Config.saveConfig()
        }
    })

    val beatport = Beatport(Config.prop)
    val tidal = Tidal(Config.prop)
    val spotify = Spotify()

    val genres = HashMap<Int, String>()
    for (genre in beatport.api.getGenres(false)) {
        genres[genre.id] = genre.name
    }
    genres[0] = "Spotify Release Radar"

    while (true) {
        println(genres)
        println("Choose genre")
        val scanner = Scanner(System.`in`)
        val choice = scanner.nextLine().toInt()

        if (choice == 0) {
            tidal.createPlaylist(
                "Release Radar",
                spotify.getReleaseRadar().map { Track(0, it.artist, it.title, it.duration, it.artwork, it.url) })
            continue
        }

        val tracks = mutableListOf<Track>()
        while (true) {
            val list = beatport.api.getTop100(choice.toString(), false)
            if (list.isEmpty()) break
            tracks.addAll(list)
        }
        tidal.createPlaylist("Top 100 ${genres[choice]}", tracks)
    }
}

object Config {
    val prop = Properties()

    fun readConfig() {
        val file = File("config.properties")
        if (!file.exists())
            return
        FileInputStream(file).use { prop.load(it) }
    }

    fun saveConfig() {
        val file = File("config.properties")
        FileOutputStream(file).use {
            prop.store(it, "")
        }
    }
}