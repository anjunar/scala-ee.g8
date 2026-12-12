package $package$

import com.anjunar.scalaee.cdi.context.ApplicationScoped
import com.anjunar.scalaee.rs.Path

import scala.concurrent.Future

/** The tasks, kept in memory: one bean for the whole application. */
@ApplicationScoped
class TaskStore:
  private var tasks = Vector.empty[Task]

  def all: Seq[Task] = synchronized(tasks)

  def add(task: Task): Task = synchronized {
    tasks = tasks :+ task
    task
  }

/** The resource: the contract, implemented. The methods take their HTTP method and media types from the contract, the
  * class names its own path. CDI gives it the store.
  */
@Path("/tasks")
class TasksResource(store: TaskStore) extends TasksApi:

  override def list(): Future[Seq[Task]] = Future.successful(store.all)

  override def add(task: Task): Future[Task] = Future.successful(store.add(task))
