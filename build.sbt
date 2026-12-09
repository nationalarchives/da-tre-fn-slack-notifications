import Dependencies._

ThisBuild / scalaVersion := "2.13.18"
ThisBuild / version := "0.1.0"

val awsVersion = "2.60.2"
val jacksonVersion = "2.23.0"

dependencyOverrides ++= Seq(
  "com.fasterxml.jackson.core" % "jackson-core",
  "com.fasterxml.jackson.core" % "jackson-databind",
  "com.fasterxml.jackson.datatype" % "jackson-datatype-jdk8",
  "com.fasterxml.jackson.datatype" % "jackson-datatype-jsr310"
).map(_ % jacksonVersion)

dependencyOverrides += "com.fasterxml.jackson.core" % "jackson-annotations" % "2.23"

lazy val root = project.in(file("."))
  .settings(
    name := "da-tre-fn-slack-notifications",
    libraryDependencies ++= Seq(
      lambdaRuntimeInterfaceClient
    ),
    assembly / assemblyOutputPath := file("target/function.jar")
  )

assembly / assemblyMergeStrategy := {
  case PathList("META-INF", "MANIFEST.MF") => MergeStrategy.discard
  case _                        => MergeStrategy.first
}

libraryDependencies ++= Seq(
  "com.github.sbt" % "junit-interface" % "0.13.3" % Test,
  "org.scalatest" %% "scalatest" % "3.2.20" % Test,
  "org.scalatestplus" %% "mockito-4-11" % "3.2.18.0" % Test,
  "uk.gov.nationalarchives" % "da-transform-schemas" % "2.16",
  "com.amazonaws" % "aws-lambda-java-events" % "3.16.1",
  "org.playframework" %% "play-json" % "3.0.6",
  "io.circe" %% "circe-generic-extras" % "0.14.4",
  "org.apache.httpcomponents" % "httpclient" % "4.5.14"
)

val circeVersion = "0.14.17"
libraryDependencies ++= Seq(
  "io.circe" %% "circe-core",
  "io.circe" %% "circe-generic",
  "io.circe" %% "circe-parser"
).map(_ % circeVersion)
