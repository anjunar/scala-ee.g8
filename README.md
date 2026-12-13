# Scala EE template

A [Giter8](https://www.foundweekends.org/giter8/) template for a first Scala EE application: a small list of tasks with a
server on the JVM and a page in the browser. Both use the same model and the same REST contract. It is built from the
released versions on Maven Central, so nothing has to be published locally.

```sh
sbt new anjunar/scala-ee.g8
cd scala-ee-tasks
sbt "client/fastLinkJS; server/run"
```

Then open http://localhost:8080. It needs JDK 25 and sbt; sbt fetches everything else.

`sbt new` asks for a name, an organization and a package; press Enter three times to take the defaults.

## What you get

- `shared`: the model, with its constraints in annotations, and the REST contract, a trait. Compiled for both sides.
- `server`: the contract implemented as a [JAX-RS](https://github.com/anjunar/scala-ee-jax-rs) resource,
  [CDI](https://github.com/anjunar/scala-ee-cdi) that puts the application together, and
  [Servlet](https://github.com/anjunar/scala-ee-servlet) that serves it.
- `client`: the page in [Scala EE UI](https://github.com/anjunar/scala-ee-ui), with a form that shows the model's
  constraints before anything is sent, and calls through the same trait.
- A test that assembles the application without a server and calls it through the contract.

A larger application, with a database, sign-in, mail and pages rendered on the server, is
[scala-ee-blog-projekt](https://github.com/anjunar/scala-ee-blog-projekt), also built from Maven Central. The
[tutorial](https://docs.anjunar.com/en/tutorial) walks through it.

## Changing the template

The files are in `src/main/g8`. Check a change by generating a project from the working copy, outside this folder:

```sh
sbt new file:///path/to/scala-ee.g8 --name=trial
cd trial
sbt "server/testFull; client/fastLinkJS"
```

Sbt reads a local template through git, so commit first. The workflow does the same on every push.

## Licence

[MIT](LICENSE)
