package org.example.kafka
package kakfaConsumer

import org.apache.kafka.clients.consumer.{ConsumerRecords, KafkaConsumer}

import java.time.Duration
import java.util.{Collections, Properties}
import scala.jdk.CollectionConverters.IterableHasAsScala

object KafkaConsumer extends App {
  val props = new Properties()
  props.put("bootstrap.servers", "localhost:9092")
  props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
  props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
  props.put("group.id", "scala-consumer-group-v2")
  props.put("auto.offset.reset", "earliest")

  val consumer = new KafkaConsumer[String, String](props)
  consumer.subscribe(Collections.singletonList("solvei8"))


  println("Waiting for messages...")
  while (true) {
    val records: ConsumerRecords[String, String] = consumer.poll(Duration.ofMillis(1000))
    for (record <- records.asScala) {
      println(s"Consumed: ${record.key()} => ${record.value()}")
    }
  }
}
