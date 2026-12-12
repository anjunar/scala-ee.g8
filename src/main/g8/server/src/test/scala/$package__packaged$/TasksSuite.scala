package $package$

import com.anjunar.scalaee.annotation.Priority
import com.anjunar.scalaee.cdi.inject.{Alternative, Produces, Singleton}
import com.anjunar.scalaee.cdi.se.SeContainerInitializer
import com.anjunar.scalaee.json.mapper.JsonMapper
import com.anjunar.scalaee.rs.BadRequestException
import com.anjunar.scalaee.rs.client.ClientBuilder
import com.anjunar.scalaee.rs.json.mapper.JsonMapperFeature
import com.anjunar.scalaee.servlet.cdi.{ServerStartup, ServletCdiExtension}

import scala.concurrent.Await
import scala.concurrent.duration.*

/** In tests this takes the place of `Address`: the server listens on a free port. */
@Alternative
@Priority(1)
@Singleton
class TestAddress:
  @Produces
  def startup: ServerStartup = ServerStartup(host = "127.0.0.1", port = 0)

class TasksSuite extends munit.FunSuite:

  /** The application as `Server` starts it, called through the contract as the browser calls it. */
  private def withTasks[T](body: TasksApi => T): T =
    val container = SeContainerInitializer().initialize()
    try
      val port   = container.beanManager.getExtension[ServletCdiExtension].running.get.listeners.head.address.port
      val client = ClientBuilder.newBuilder.register(JsonMapperFeature(JsonMapper.permitAll)).build()
      body(client.target(s"http://127.0.0.1:\$port/api").proxy[TasksApi])
    finally container.close()

  test("a task that was added is listed"):
    withTasks { tasks =>
      val task = new Task
      task.title.set("Test the contract")
      Await.result(tasks.add(task), 5.seconds)
      val listed = Await.result(tasks.list(), 5.seconds)
      assertEquals(listed.map(_.title.get), Seq("Test the contract"))
    }

  test("a blank title is refused"):
    withTasks { tasks =>
      intercept[BadRequestException](Await.result(tasks.add(new Task), 5.seconds))
    }
