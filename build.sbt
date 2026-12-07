name := "store"
organization := "objektwerks"
version := "0.1-SNAPSHOT"
scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  Seq(
    "ch.qos.logback" % "logback-classic" % "1.6.6",
    "org.scalatest" %% "scalatest" % "3.2.19" % Test
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)
