package org.example.kafka
package kafkaProducer

import org.apache.kafka.clients.producer.{KafkaProducer, ProducerRecord}
import org.example.kafka.models.Message
import play.api.libs.json.Json

import java.util.Properties

object KafkaProducer extends App{
  val props = new Properties()
  props.put("bootstrap.servers", "localhost:9092")
  props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer")
  props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")

  val producer = new KafkaProducer[String, String](props)

  val topic = "solvei8"

  // Create JSON message
  val msg = Message("Adarsh", "Kafka is working!", "2025-07-26T23:30:00Z")
  val jsonString = Json.toJson(msg).toString()

  val record = new ProducerRecord[String, String](topic, null, jsonString)
  producer.send(record)

  println(s"Sent: $jsonString")
  producer.close()

}
