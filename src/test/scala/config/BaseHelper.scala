package config

import scala.util.Random
import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ChainBuilder
import io.gatling.http.protocol.HttpProtocolBuilder
import scala.concurrent.duration._

object BaseHelper {


  val base_url = "http://wp/"
  val href_finder = "a[href*='http://wp/products/']"
  

  def extractRandomValue(sourceKey: String, targetKey: String): ChainBuilder = {
    exec(session => {
      val allItems = session(sourceKey).as[Seq[String]]
      val randomItem = Random.shuffle(allItems).head
      
      session.set(targetKey, randomItem)
    })
  }


  def ThinkTimer(minSeconds: Int, maxSeconds: Int): ChainBuilder = {
    val minMillis = minSeconds * 1000
    val maxMillis = maxSeconds * 1000

    val pauseDuration = Random.between(minMillis, maxMillis + 1)

    pause(pauseDuration.milliseconds)
  }

  val httpProtocol: HttpProtocolBuilder = http
    .acceptHeader("*/*")
    .acceptEncodingHeader("gzip, deflate, br")
    .acceptLanguageHeader("en-GB,en-US,en;q=0.9,en; q=0.8")
    .upgradeInsecureRequestsHeader("1")
    .userAgentHeader("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko)")
}