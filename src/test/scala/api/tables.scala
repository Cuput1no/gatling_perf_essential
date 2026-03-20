package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object tables {
    def tablesPage(): ChainBuilder = {
        exec(
            http("Tables Page")
                .get(base_url + "tables")
                .check(
                    css(href_finder, "href")
                        .findAll
                        .saveAs("allTableLinks")
                )
        )   
    }
}