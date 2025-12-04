lazy val root = project
  .in(file("."))
  .settings(
    name := "scala3-example-project",
    description := "Example sbt project that compiles using Scala 3",
    version := "0.1.0",
    scalaVersion := "3.7.4",
    scalacOptions ++= Seq("-deprecation"),
    libraryDependencies += "org.scalameta" %% "munit" % "1.2.1" % Test,
    libraryDependencies += "com.linecorp.armeria" % "armeria" % "1.14.0",
    libraryDependencies += "com.fasterxml.jackson.core" % "jackson-databind" % "2.20.1"
  )
