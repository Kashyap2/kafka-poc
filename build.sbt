ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.13"

lazy val root = (project in file("."))
  .settings(
    name := "kafka-poc",
    idePackagePrefix := Some("org.example.kafka")
  )


libraryDependencies ++= Seq(
  "org.apache.kafka" %% "kafka" % "3.7.0",
  "org.apache.kafka" % "kafka-clients" % "3.7.0",
  "com.typesafe.play" %% "play-json" % "2.10.0-RC6" // JSON lib
)