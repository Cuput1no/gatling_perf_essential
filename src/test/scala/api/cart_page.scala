package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object cart_page {

    def cartPage(): ChainBuilder = {
        exec(
            http("Cart Page")
                .get(base_url + "cart")
                .check(
                    status.is(200),
                    regex("""name="cart_content"\s+value='([^']+)'""").saveAs("CartContent"),
                    regex("""value="([^"]+)"\s+name="trans_id"""").saveAs("TransID"),
                    regex("""name="total_net"\s+value="([^"]+)"""").saveAs("TotalNet"),
                    regex("""name="p_id\[\]".*?value="([^"]+)"""").findAll.saveAs("ProductIDs"),
                    regex("""name="p_quantity\[\]"\s+value="([^"]+)"""").findAll.saveAs("ProductQuantities"),
                    regex("""data-price="([^"]+)"""").findAll.saveAs("ProductPrices")
                    
                )
            )
            
    }
}