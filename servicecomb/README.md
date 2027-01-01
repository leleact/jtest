# ServiceComb greeting demo

Both modules run on Java 21 and start a Spring context with `BeanUtils.init()`.
The `jtest.servicecomb-conventions` plugin imports the Java Chassis BOM selected by
`java-chassis-deps` in [the version catalog](../gradle/libs.versions.toml).
Java Chassis 2.9.5 manages Spring Framework 6.2.5 and references the Spring Boot 3.4.9 BOM.
Keep the shared Boot 4 and Spring Cloud BOMs out of these modules. Run the demos in
separate JVMs from Boot 4 applications so each uses its own Spring classpath.
ServiceComb's `CseResponseEntityResponseExtractor` calls `ClientHttpResponse.getRawStatusCode()`,
which Spring Web 7 removed. Forcing Spring Web 7 onto these modules can cause a
`NoSuchMethodError` when reading a response.

Build both modules from the repository root.

```sh
./gradlew :servicecomb:servicecomb-server:build :servicecomb:servicecomb-client:build
```

Run the server's `com.github.leleact.jtest.servicecomb.server.Main` first, then
the client's `com.github.leleact.jtest.servicecomb.client.Main` using their respective
module classpaths. Discovery uses UDP multicast on port 6666. The server listens on
port 8101 and the client on port 8100. Five seconds after registration the client
posts to `/greet/hello` and logs `response: hello, abc`.
