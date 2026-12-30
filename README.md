# Sample Maven Java Web App

A lightweight landing page served by a Java 17 HTTP server. The page is in
`src/main/resources/index.html`; the server binds to `127.0.0.1` by default.

## Build and test

```shell
mvn test
mvn package
```

## Run

After building, start the web server from the project root:

```shell
java -cp target/classes com.example.WebPageServer
```

Open [http://localhost:8080](http://localhost:8080) in a browser. To use a
different port, pass it as the first argument:

```shell
java -cp target/classes com.example.WebPageServer 9090
hxsahxashv
```
