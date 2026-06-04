import Dependencies._

ThisBuild / scalaVersion     := "2.12.20"
ThisBuild / version          := "1.0.0-dev"
ThisBuild / organization     := "cloud.clever"
ThisBuild / organizationName := "Clever Cloud"

lazy val root = (project in file("."))
  .settings(
    name := "otoroshi-plugin-dynamic-js-modules",
    resolvers += "jitpack" at "https://jitpack.io",
    libraryDependencies ++= Seq(
      "fr.maif" %% "otoroshi" % "17.16.0" % "provided" excludeAll(ExclusionRule("fr.maif", "wasm4s")),
      "fr.maif" %% "wasm4s" % "4.1.2" classifier "bundle",
      munit % Test
    )
  )
