package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder


object add_product{
    def addProduct(): ChainBuilder = {
        exec(
            http("Add Product To Cart")
                .post(base_url + "wp-admin/admin-ajax.php")
                .formParam("action", "ic_add_to_cart")
                .formParam("add_cart_data","current_product=${ProductID}&cart_content=&current_quantity=${Quantity}")
                .formParam("cart_container",0)
                .formParam("cart_widget",0)
            )
    }
}
