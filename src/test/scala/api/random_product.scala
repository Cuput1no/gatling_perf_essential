
package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object random_product {

    def randomProduct(url: String): ChainBuilder = {
        exec(
            http("Random Product Page")
                .get(url)
                .check(
                    status.is(200),
                    regex("""name="current_product"\s+value="([^"]+)"""").saveAs("ProductID"),
                    regex("""name="current_quantity"[^>]+value="([^"]+)"""").saveAs("Quantity")
                    
                )
            )
    }
}