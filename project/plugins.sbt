resolvers += ("ICOS CP Nexus repo" at "https://repo.icos-cp.eu/content/groups/public")

addSbtPlugin("io.spray" % "sbt-revolver" % "0.10.0")

addSbtPlugin("org.playframework.twirl" % "sbt-twirl" % "2.0.9")

addSbtPlugin("se.lu.nateko.cp" % "icoscp-sbt-deploy" % "0.4.2")

addSbtPlugin("org.scala-js" % "sbt-scalajs" % "1.23.0")

addSbtPlugin("org.portable-scala" % "sbt-scalajs-crossproject" % "1.4.0")
