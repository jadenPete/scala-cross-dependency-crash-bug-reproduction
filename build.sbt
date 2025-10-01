lazy val foo = project
  .in(file("foo"))
  .dependsOn(bar)
  .settings(
    name := "foo",
    scalaVersion := "2.13.16",
    scalacOptions += "-Ytasty-reader",
  )

lazy val bar = project
  .in(file("bar"))
  .dependsOn(bizz)
  .settings(
    name := "bar",
    scalaVersion := "2.13.16",
    scalacOptions += "-Ytasty-reader",
  )

lazy val bizz = project
  .in(file("bizz"))
  .settings(
    name := "program",
    scalaVersion := "3.6.3",
  )

lazy val root = project
  .in(file("."))
  .aggregate(foo, bar, bizz)
  .settings(
    name := "scala-cross-dependency-crash-bug-reproduction"
  )
