package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object home {

    def HomePage(): ChainBuilder = {
        exec(
            http("Home Page")
                .get(base_url)
            )
    }
}