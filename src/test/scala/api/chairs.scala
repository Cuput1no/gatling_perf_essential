package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder


object chairs {

    def chairsPage(): ChainBuilder = {
        exec(
            http("Chairs Page")
                .get(base_url + "chairs")
                .check(
                    css(href_finder, "href")
                        .findAll
                        .saveAs("allChairLinks")
                )
        )   
    }

}