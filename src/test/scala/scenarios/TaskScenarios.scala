package scenarios

import api._
import config.BaseHelper
import io.gatling.core.structure.ScenarioBuilder
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object TaskScenarios {

    def scnTaskScenario(): ScenarioBuilder = {
        
        scenario("Task Scenario")
            .exec(flushHttpCache)
            .exec(flushSessionCookies)
            .exitBlockOnFail(
                group("Home Page") {
                    exec(api.home.HomePage())
                    .exec(BaseHelper.ThinkTimer(1,3))
                }
                .group("Tables Page") {
                    exec(api.tables.tablesPage())
                    .exec(BaseHelper.ThinkTimer(3,6))
                    .exec(BaseHelper.extractRandomValue("allTableLinks", "randomTable"))
                    .exec(api.random_product.randomProduct("${randomTable}"))
                    .exec(BaseHelper.ThinkTimer(3,5))
                    .exec(api.add_product.addProduct())
                    .exec(BaseHelper.ThinkTimer(1,2))
                }

                .randomSwitch(
                    50.0 -> group("Chairs Page") {
                    exec(api.chairs.chairsPage())
                    .exec(BaseHelper.ThinkTimer(4,8))
                    .exec(BaseHelper.extractRandomValue("allChairLinks", "randomChair"))
                    .exec(api.random_product.randomProduct("${randomChair}"))
                    .exec(BaseHelper.ThinkTimer(3,5))
                    .exec(api.add_product.addProduct())

                }
                )

                .randomSwitch(
                    30.0 -> group("Cart Page") {
                    exec(api.cart_page.cartPage())
                    .exec(BaseHelper.ThinkTimer(2,7))
                    .exec(api.place_an_order.placeAnOrder())
                    .exec(BaseHelper.ThinkTimer(10,25))
                    .exec(api.submit_order.submitOrder())
                }
            )
        )
    }     
}

