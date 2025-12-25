lazy val module1 = project
  .in(file("module1"))
  .settings(
    name := "module1",
    version := "0.1.0",
    scalaVersion := "3.7.4",
    libraryDependencies += "com.typesafe.play" %% "play-json" % "2.10.0"
  )
