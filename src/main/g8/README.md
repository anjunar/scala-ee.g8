# Tasks on Scala EE

A server on the JVM and a page in the browser. Both use the same model and the same REST contract, written once.

## Run it

JDK 25, sbt and the Scala EE `2.0.0` artifacts.

```sh
sbt "client/fastLinkJS; server/run"
```

Then open http://localhost:8080. Leave the title empty to see the model's constraint in the form. `PORT` and `HOST` in the
environment change where the server listens; by default only this computer reaches it.

`sbt server/test` assembles the application without a server and calls it through the contract.

While you work, keep `sbt ~client/fastLinkJS` running in one terminal and `sbt server/run` in another: after a change to
the page, reload the browser.

## What is where

| Module | Runs on | Contents |
|---|---|---|
| `shared` | JVM and browser | `Task`, the model with its constraints; `TasksApi`, the REST contract |
| `server` | JVM | `TasksResource`, the contract implemented; `TaskStore`, a CDI bean that keeps the tasks in memory; `Server`, the start |
| `client` | browser | `TaskList`, the page; `Client`, its start |

`public/` holds `index.html` and, once linked, the browser's program in `public/js`.

The server prints CDI's warning C301 about the `@Path` of `TasksApi`. It is harmless: CDI ignores the annotation there, and
JAX-RS reads it.

## Where to go next

Each member of the family has a guide in its repository:
[Property](https://github.com/anjunar/scala-ee-property), [Validation](https://github.com/anjunar/scala-ee-validation),
[CDI](https://github.com/anjunar/scala-ee-cdi), [JAX-RS](https://github.com/anjunar/scala-ee-jax-rs),
[JSON mapper](https://github.com/anjunar/scala-ee-json-mapper), [Servlet](https://github.com/anjunar/scala-ee-servlet),
[UI](https://github.com/anjunar/scala-ee-ui). For a database, sign-in, mail, web sockets and one transaction over
database and mail there are [ORM](https://github.com/anjunar/scala-ee-orm),
[Security](https://github.com/anjunar/scala-ee-security), [Mail](https://github.com/anjunar/scala-ee-mail),
[WebSocket](https://github.com/anjunar/scala-ee-websocket) and
[Transaction](https://github.com/anjunar/scala-ee-transaction).
