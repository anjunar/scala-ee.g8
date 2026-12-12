package $package$

import com.anjunar.scalaee.cdi.inject.{Produces, Singleton}
import com.anjunar.scalaee.cdi.se.SeContainerInitializer
import com.anjunar.scalaee.http.ResourceManager
import com.anjunar.scalaee.json.mapper.JsonMapper
import com.anjunar.scalaee.json.mapper.spi.AccessControl
import com.anjunar.scalaee.json.mapper.validation.{forMapper, validation}
import com.anjunar.scalaee.rs.ApplicationPath
import com.anjunar.scalaee.rs.core.{Application, Feature, FeatureContext}
import com.anjunar.scalaee.rs.ext.Provider
import com.anjunar.scalaee.rs.json.mapper.JsonMapperFeature
import com.anjunar.scalaee.servlet.cdi.{DeploymentCustomizer, ServerStartup, ServletCdiExtension}
import com.anjunar.scalaee.validation.ValidatorFactory

/** The REST application: every resource under `/api`. */
@ApplicationPath("api")
class Api extends Application

/** Objects travel as JSON. The mapper validates what it reads against the model's constraints. */
@Provider
class Json extends Feature:

  private val mapper =
    val builder = JsonMapper.builder.access(AccessControl.permitAll)
    builder.validation(ValidatorFactory.builder.forMapper(builder).build()).build()

  override def configure(context: FeatureContext): Boolean = JsonMapperFeature(mapper).configure(context)

/** The browser's files: `public/` beside the build, `index.html` at `/`. */
@Singleton
class Web:
  @Produces
  def files: DeploymentCustomizer =
    _.setResourceManager(ResourceManager.directory("public")).setWelcomePages("index.html")

/** Where the server listens: on this computer only, at port 8080. `HOST` and `PORT` change that. */
@Singleton
class Address:
  @Produces
  def startup: ServerStartup =
    ServerStartup(host = sys.env.getOrElse("HOST", "127.0.0.1"), port = sys.env.get("PORT").fold(8080)(_.toInt))

object Server:
  def main(args: Array[String]): Unit =
    val container = SeContainerInitializer().initialize()
    val address   = container.beanManager.getExtension[ServletCdiExtension].running.get.listeners.head.address
    println(s"Tasks on http://localhost:\${address.port}/")
