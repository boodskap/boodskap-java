# Boodskap SDK for Java

Send values to your Space. Java 11 or newer (Android too), no dependencies: the JDK alone.

```
mvn install
```

builds `target/boodskap-0.1.0.jar` from this folder. Without Maven, `javac` is enough:
`javac --release 11 -d classes $(find src/main/java -name '*.java')`.

```java
import boodskap.*;

Client thing = Boodskap.connect("YOUR_SPACE_ADDRESS", "YOUR_THING_TOKEN");
thing.send(java.util.Map.of("temperature", 21.5));
```

Both values are on your Thing's page, under "Show the code". Every name you send becomes a Signal with its
own live block; there is nothing to set up first.

## What `send` does for you

- **Keeps a queue.** `send` returns at once. If the network is away, messages wait (1,000 by default; when
  more wait, the oldest is dropped) and go out in order when it is back. A program that ends right after
  `send` still delivers what it queued.
- **Tries again**, waiting a little longer each time, when the network or the server has a bad moment.
  Every try of one message carries the same random key, so it is never counted twice.
- **Stops at a limit.** When your plan's limit is reached it does not keep trying, and says which limit:

```java
try {
    thing.sendNow(Map.of("temperature", 21.5));   // sendNow waits for the answer
} catch (LimitException limit) {
    System.out.println("Limit reached: " + limit.meter() + ", " + limit.used() + " of " + limit.limit());
} catch (ProblemException problem) {
    System.out.println("Not taken: " + problem.status() + " " + problem.getMessage());
}
```

`thing.send(...)` returns a `CompletableFuture` with the API's answer. `thing.flush()` waits until
everything queued is delivered; `thing.pending()` says how many wait. `thing.close()` stops: messages that
still wait are refused, so call `flush()` first. Options go in a third argument:

```java
Client thing = Boodskap.connect("YOUR_SPACE_ADDRESS", "YOUR_THING_TOKEN",
    new Options().queueSize(200).onProblem(problem -> System.err.println(problem.getMessage())));
```

`onProblem` is told about every message that could not be delivered. `thing.send("temperature=21.5")`
sends text as it is.

## Doing what your Space asks

A button, switch or slider on a Board sends your Thing a command: a name, and sometimes a value.

```java
thing.onCommand(command -> {
    if (command.name().equals("pump")) setPump((Boolean) command.value());
});
```

When your function returns, the Space is told it was done, and the Board says "Done". If it throws, the
Space is not told, and `onProblem` hears why. A command sent while your Thing was away arrives when it is
back, for an hour. A plain press has no value: `command.value()` is `null`. The library holds a connection
open in the background (a WebSocket, the JDK's own), so a command arrives the moment it is sent. While that
connection is away it asks every two seconds instead; `thing.onCommand(handler, Duration.ofMillis(500), true)`
asks more often, and `false` as the last argument only asks. `thing.onCommand(handler).stop()` stops
listening, and so does `thing.close()`: when `stop()` returns, every command the library took has been run.
It needs the Thing's own token.

## The whole API

`boodskap.api.ApiClient` has one method for everything the API does, written from the API's own OpenAPI
document. It takes the API's address (the part of your Space address before `/v1`) and an API key:

```java
ApiClient api = new ApiClient("YOUR_API_ADDRESS", "YOUR_API_KEY");
Object made = api.postV1SpacesKeyThings("YOUR_SPACE_KEY", Map.of("name", "greenhouse"), null);
Object thing = api.getV1SpacesKeyThingsThing("YOUR_SPACE_KEY", "greenhouse");
```

A method is named after its call (`GET /v1/spaces/{key}/things/{thing}` is `getV1SpacesKeyThingsThing`); its
arguments are the parts of the path, then the body (a `Map` or `List`, sent as JSON), then the query by name
(a `Map`, may be `null`), then the headers `If-Match` and `Idempotency-Key` where the call takes them (may
be `null`). An answer is JSON as `boodskap.Json` reads it: `Map<String, Object>`, `List<Object>`, `String`,
`Long` or `Double`, `Boolean`, `null`. An answer that is not a 2xx is a `ProblemException` with `status()`,
`type()`, `title()`, `detail()` and `meter()`; at a limit of your plan it is a `LimitException`.

## Tests

```
./test.sh
```

compiles with `javac` and runs every test with a small runner of its own; nothing is downloaded. It starts
the API of this repository itself (`apps/simulator/dist/sdk-server.js`), so it needs node, the simulator
built and the data services up (`pnpm data:up`). `./test.sh --only=Json` runs the tests whose name holds
a word.

Apache-2.0.
