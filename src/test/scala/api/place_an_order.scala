package api

import config.BaseHelper._
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder

object place_an_order {

    def placeAnOrder(): ChainBuilder = {
        
        exec(session => {
      
            val ids = session("ProductIDs").as[Seq[String]]
            val qtys = session("ProductQuantities").as[Seq[String]]

            val idParams = ids.map(id => ("p_id[]", id))
            val qtyParams = qtys.map(q => ("p_quantity[]", q))

            session.set("ProductParams", idParams ++ qtyParams)
        })

        .exec(
            http("Place An Order")
                .post(base_url + "checkout")

                .formParam("cart_content","${CartContent}")
                .formParamSeq("${ProductParams}")
                .formParam("shipping","order")
                .formParam("trans_id","${TransID}")
                .formParam("total_net","${TotalNet}")
                
        )        
    }
}