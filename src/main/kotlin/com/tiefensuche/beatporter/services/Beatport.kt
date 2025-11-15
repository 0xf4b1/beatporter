package com.tiefensuche.beatporter.services

import com.tiefensuche.beatport.api.BeatportApi
import java.util.Properties

class Beatport(val prop: Properties) {

    val api =
        BeatportApi(BeatportApi.Session(prop.getProperty("beatport.clientId"), prop.getProperty("beatport.redirectUri"), ::callback))

    init {
        api.session.accessToken = prop.getProperty("beatport.accessToken")
        api.session.refreshToken = prop.getProperty("beatport.refreshToken")
        api.session.username = prop.getProperty("beatport.username")
        api.session.password = prop.getProperty("beatport.password")
        api.session.getAccessToken()
    }

    private fun callback(session: BeatportApi.Session) {
        prop.setProperty("beatport.accessToken", session.accessToken)
        prop.setProperty("beatport.refreshToken", session.refreshToken)
    }
}