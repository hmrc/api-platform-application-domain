/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.apiplatform.modules.applications.core.domain.models

import play.api.libs.json._
import uk.gov.hmrc.apiplatform.modules.common.domain.models.ClientIdFixtures
import uk.gov.hmrc.apiplatform.modules.common.utils.{BaseJsonFormattersSpec, FixedClock}

class ApplicationTokenSpec extends BaseJsonFormattersSpec with FixedClock with ClientIdFixtures {
  import ApplicationTokenSpec._

  "ApplicationToken" should {
    val expectedJsonText = jsonText

    "convert to json" in {
      val inner = Json.toJson(ClientSecretSpec.example)
      testToJsonValues(example)(
        "clientId"      -> JsString(clientIdOne.value),
        "clientSecrets" -> JsArray(Seq(inner))
      )
    }

    "read from json" in {
      testFromJson[ApplicationToken](expectedJsonText)(example)
    }
  }
}

object ApplicationTokenSpec extends FixedClock with ClientIdFixtures {
  val anAccessToken = "blahblahblah"

  val example = ApplicationToken(clientIdOne, List(ClientSecretSpec.example))

  val jsonText = s"""{"clientId":"$clientIdOne","clientSecrets":[${ClientSecretSpec.jsonText}]}"""
}
