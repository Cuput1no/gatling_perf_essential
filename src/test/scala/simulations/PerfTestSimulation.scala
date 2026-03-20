package simulations

import io.gatling.core.Predef._
import scenarios.TaskScenarios._
import config.BaseHelper.httpProtocol
import scala.concurrent.duration._

class PerfTestSimulation extends Simulation {

  setUp(
    scnTaskScenario().inject(
      // 1. Розгін (Ramp up): поступове збільшення кількості паралельних користувачів 
      // Від 1 до 6 одночасних юзерів протягом 1 хвилини
      rampConcurrentUsers(1).to(6).during(1.minutes),
      
      // 2. Стабільна фаза (Steady state): 
      // Тримаємо рівно 6 активних користувачів у системі протягом 10 хвилин
      constantConcurrentUsers(6).during(10.minutes)
    )
  ).protocols(httpProtocol)       
}