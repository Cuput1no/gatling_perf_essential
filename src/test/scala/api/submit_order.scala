package api

import config.BaseHelper._
import io.gatling.http.Predef._
import io.gatling.core.Predef._
import io.gatling.core.structure.ChainBuilder


object submit_order {

    val userFeeder = csv("data/users.csv").circular

    def submitOrder(): ChainBuilder = {

        feed(userFeeder)

        .exec(session => {
      
            val ids = session("ProductIDs").as[Seq[String]]
            val prices = session("ProductPrices").as[Seq[String]]

            val PriceParams = ids.zip(prices).map { case (id, price) =>
                (s"product_price_${id}", price)
            }

            session.set("ProductPrices", PriceParams)
        })

        .exec(
            http("Submit Order")
                .post(base_url + "checkout")
                
                .formParam("ic_formbuilder_redirect","http://localhost/thank-you")
                .formParam("cart_content","${CartContent}")
                .formParamSeq("${ProductPrices}")
                .formParam("total_net","${TotalNet}")
                .formParam("trans_id","${TransID}")
                .formParam("shipping","order")
                .formParam("cart_content","${CartContent}")
                .formParam("cart_type","order")
                .formParam("cart_inside_header_1", "<b>BILLING ADDRESS</b>")
        
                .formParam("cart_company", "${cart_company}") 
                .formParam("cart_name", "${full_name}")
                .formParam("cart_address", "${address}")
                .formParam("cart_postal", "${postal_code}")
                .formParam("cart_city", "${city}")
                .formParam("cart_country", "${cart_country}")
                .formParam("cart_state", "")
                .formParam("cart_phone", "${phone}")
                .formParam("cart_email", "${email}")
                .formParam("cart_comment", "${comment}")
                
                .formParam("cart_inside_header_2", "<b>DELIVERY ADDRESS</b> (FILL ONLY IF DIFFERENT FROM THE BILLING ADDRESS)")
                .formParam("cart_s_company", "")
                .formParam("cart_s_name", "")
                .formParam("cart_s_address", "")
                .formParam("cart_s_postal", "")
                .formParam("cart_s_city", "")
                .formParam("cart_s_country", "")
                .formParam("cart_s_state", "")
                .formParam("cart_s_phone", "")
                .formParam("cart_s_email", "")
                .formParam("cart_s_comment", "")
                
                .formParam("cart_submit", "Place Order")
                
                
        )        
    }
}