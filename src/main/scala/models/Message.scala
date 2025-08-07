package org.example.kafka
package models
import play.api.libs.json._

case class Message(name: String, message: String, timestamp: String)

// Implicit JSON formatter
object Message {
  implicit val format: OFormat[Message] = Json.format[Message]
}