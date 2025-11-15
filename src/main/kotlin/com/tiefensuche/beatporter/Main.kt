package com.tiefensuche.beatporter

import com.tiefensuche.beatport.api.Track
import com.tiefensuche.beatporter.services.Beatport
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

    val genres = HashMap<Int, String>()
    for (genre in beatport.api.getGenres(false)) {
        genres[genre.id] = genre.name
    }

    while (true) {
        println(genres)
        println("Choose genre")
        val scanner = Scanner(System.`in`)
        val choice = scanner.nextLine().toInt()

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