# TP 01

<dependencies>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-actuator</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc</artifactId>
		</dependency>

		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-devtools</artifactId>
			<scope>runtime</scope>
			<optional>true</optional>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-actuator-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc-test</artifactId>
			<scope>test</scope>
		</dependency>
	</dependencies>

si il n'y a pas de <version>, la version la plus recente (release) est prise.

[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 3.303 s -- in org.sebsy.bestioles.BestiolesApplicationTests
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  5.620 s
[INFO] Finished at: 2026-12-02T11:22:19+01:00
[INFO] ------------------------------------------------------------------------

2026-12-02T11:23:41.462+01:00  INFO 23677 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 1.514 seconds (process running for 1.794)

{"groups":["liveness","readiness"],"status":"UP"}

Bonjour, Lea !Bonjour, monde !Bonjour, monde !⏎ 

Salut, Lea !Salut, monde !Salut, monde !⏎

2026-12-02T11:39:37.031+01:00  INFO 31395 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 0.215 seconds (process running for 100.844)


les deux résultats difère care le premier devais lacer le projet entier, alors que le deuxième devais juste relancer le fichier HelloController

Salut, Lea !Salut, monde !Salut, monde !⏎  

<details>
<summary>error:</summary>
{"timestamp":"2026-12-02T10:42:59.963Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource hello for request '/hello'.\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:890)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\n\tat java.base/java.lang.Thread.run(Thread.java:1527)\n","message":"No static resource hello.","path":"/hello"}{"timestamp":"2026-12-02T10:42:59.992Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource hello for request '/hello'.\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:890)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\n\tat java.base/java.lang.Thread.run(Thread.java:1527)\n","message":"No static resource hello.","path":"/hello"}{"timestamp":"2026-12-02T10:42:59.999Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource hello for request '/hello'.\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:890)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\n\tat java.base/java.lang.Thread.run(Thread.java:1527)\n","message":"No static resource hello.","path":"/hello"}⏎    
</details>

Bestioles application n'est pas dans son dossier par défaut, il faut donc soit explicité l'endroit ou est situé le fichier, soit le lasier dans son edroit par défaut

DispatcherServletAutoConfiguration matched:
- @ConditionalOnClass found required class 'org.springframework.web.servlet.DispatcherServlet' (OnClassCondition)
- found 'session' scope (OnWebApplicationCondition)

DispatcherServletAutoConfiguration.DispatcherServletConfiguration matched:
- @ConditionalOnClass found required class 'jakarta.servlet.ServletRegistration' (OnClassCondition)
- Default DispatcherServlet did not find dispatcher servlet beans (DispatcherServletAutoConfiguration.DefaultDispatcherServletCondition)

DispatcherServletAutoConfiguration.DispatcherServletRegistrationConfiguration matched:
- @ConditionalOnClass found required class 'jakarta.servlet.ServletRegistration' (OnClassCondition)
- DispatcherServlet Registration did not find servlet registration bean (DispatcherServletAutoConfiguration.DispatcherServletRegistrationCondition)

DispatcherServletAutoConfiguration.DispatcherServletRegistrationConfiguration#dispatcherServletRegistration matched:
- @ConditionalOnBean (names: dispatcherServlet types: org.springframework.web.servlet.DispatcherServlet; SearchStrategy: all) found bean 'dispatcherServlet' (OnBeanCondition)

tools.jackson.databind.json.JsonMapper

spring-boot-devtools n'est pas enbarqué dans le jar car dans pom.xml: <scope>test</scope>

Main-Class: org.springframework.boot.loader.launch.JarLauncher

Start-Class: org.sebsy.bestioles.BestiolesApplication

Main-class lance le projet, et start-class lance BestiolesApplication

2026-12-02T11:57:33.665+01:00  INFO 38941 --- [bestioles] [           main] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 3.463 seconds (process running for 3.888)

Salut, Adrien !⏎ 


# TP 02

***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 1 of constructor in org.sebsy.bestioles.service.AdoptionService required a bean of type 'java.time.Clock' that could not be found.


Action:

Consider defining a bean of type 'java.time.Clock' in your configuration.

adoptionService
dependencies
0	"emailNotifier"
1	"clock"
type	"org.sebsy.bestioles.service.AdoptionService"

clock
dependencies
0	"horlogeConfig"
type	"java.time.Clock$SystemClock"

***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in org.sebsy.bestioles.service.AdoptionService required a single bean, but 2 were found:
- emailNotifier: defined in file [/home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/target/classes/org/sebsy/bestioles/notif/EmailNotifier.class]
- smsNotifier: defined in file [/home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/target/classes/org/sebsy/bestioles/notif/SmsNotifier.class]

This may be due to missing parameter name information

Action:

Consider marking one of the beans as @Primary, updating the consumer to accept multiple beans, or using @Qualifier to identify the bean that should be consumed

Ensure that your compiler is configured to use the '-parameters' flag.
You may need to update both your build tool settings as well as your IDE.
(See https://github.com/spring-projects/spring-framework/wiki/Spring-Framework-6.1-Release-Notes#parameter-name-retention)

sans @Primary, Spring ne peut pas choisir, il renvoie donc une erreur

2026-12-02T15:23:10.601+01:00  INFO 87733 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 1.336 seconds (process running for 1.587)

dependencies
0	"emailNotifier"
1	"clock"


[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0

le jer ne se produit pas car il tests si l'application fonctionne avant de créer le jar

rappelService
dependencies
0	"smsNotifier"

alerteService
dependencies
0	"emailNotifier"
1	"smsNotifier"

***************************
APPLICATION FAILED TO START
***************************

Description:

The dependencies of some of the beans in the application context form a cycle:

┌─────┐
|  chenil defined in file [/home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/target/classes/org/sebsy/bestioles/cycle/Chenil.class]
↑     ↓
|  soigneur defined in file [/home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/target/classes/org/sebsy/bestioles/cycle/Soigneur.class]
└─────┘


Action:

Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.

```shell
./mvnw spring-boot:run -Dspring-boot.run.arguments="--server.port=8081 --spring.main.allow-circular-references=true"
```

Action:

Despite circular references being allowed, the dependency cycle between beans could not be broken. Update your application to remove the dependency cycle.


chenil
dependencies
0	"soigneur"
1	"registre"

soigneur
dependencies
0	"registre"

registre
dependencies	[]

nom du bean: smsNotifier


# TP 03

1:?

4:
```shell
2026-12-02T16:18:13.575+01:00  INFO 101161 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 1.508 seconds (process running for 1.761)
    >>> Refuge des Bestioles : 30 places
```
5: 0 est inférieur a 1 : donc crash
```shell
 Property: bestioles.refuge.capaciteMax
    Value: "0"
    Origin: class path resource [application.yaml] - 16:19
    Reason: doit être supérieur ou égal à 1
```

7: on ne veux pas exposer au public comment l'application fonctionne.

12: 

| # | Lancement | Prédiction | Obtenu |
| - | --------- | ---------- | ------ |
| 1 | `java -jar target/bestioles-0.0.1-SNAPSHOT.jar` | Refuge des Bestioles : 30 places | Refuge des Bestioles : 30 places |
| 2 | idem, `--spring.profiles.active=dev` | Refuge (dev) : 12 places | Refuge (dev) : 12 places |
| 3 | idem 2, avec la variable `BESTIOLES_REFUGE_CAPACITEMAX=12` | Refuge (dev) : 12 places | Refuge (dev) : 5 places |
| 4 | idem 2, `--bestioles.refuge.capacite-max=7` en plus | Refuge (dev) : 7 places | Refuge (dev) : 7 places |
| 5 | idem 2, avec la variable à 12 **et** l'argument à 7 | Refuge (dev) : 7 places | Refuge (dev) : 7 places |

13: ordre
1. argument
2. variable
3. profile actif
4. application.yaml

6:
    prédiction : crash => String != int

***************************
APPLICATION FAILED TO START
***************************

Description:

Failed to bind properties under 'bestioles.refuge.capacite-max' to int:

    Property: bestioles.refuge.capacite-max
    Value: "trente"
    Origin: class path resource [application.yaml] - 11:19
    Reason: failed to convert java.lang.String to @jakarta.validation.constraints.Min @jakarta.validation.constraints.Max int (caused by java.lang.NumberFormatException: For input string: "trente")

Action:

Update your application's configuration

7: >>> Refuge (dev) : 5 places

8: 
prediction:
adoptionService
dependencies
0	"emailNotifier"
1	"clock"

rappelService
dependencies
0	"smsNotifier"

alerteService
dependencies
0	"consoleNotifier"
1	"smsNotifier"

9:

dev:
    adoptionService
    dependencies
    0	"consoleNotifier"
    1	"clock"
    
    rappelService
    dependencies
    0	"smsNotifier"
    
    alerteService
    dependencies
    0	"consoleNotifier"
    1	"smsNotifier"
prod:
    adoptionService
    dependencies
    0	"emailNotifier"
    1	"clock"
    
    rappelService
    dependencies
    0	"smsNotifier"
    
    alerteService
    dependencies
    0	"emailNotifier"
    1	"smsNotifier"

10:
adoptionService
dependencies
0	"consoleNotifier"
1	"clock"

alerteService
dependencies
0	"consoleNotifier"
1	"smsNotifier"

11:  prediction: crash: emailcontact n'est pas défini

***************************
APPLICATION FAILED TO START
***************************

Description:

Binding to target org.sebsy.bestioles.config.RefugeProperties failed:

    Property: bestio>>> Refuge des Bestioles : 30 placesles.refuge.emailContact
    Value: ""
    Origin: class path resource [application-prod.yaml] from bestioles-0.0.1-SNAPSHOT.jar - 12:19
    Reason: ne doit pas être vide


Action:

Update your application's configuration


```shell
>>> Refuge des Bestioles : 30 places
```

Pour aller plus loin TP-03

{
"name": "bestioles.refuge.capacite-max",
"type": "java.lang.Integer",
"sourceType": "org.sebsy.bestioles.config.RefugeProperties",
"defaultValue": 0
},


{
"name": "bestioles.refuge.capacite-max",
"type": "java.lang.Integer",
"sourceType": "org.sebsy.bestioles.config.RefugeProperties",
"defaultValue": 0
},

# TP 04

4:
color      VARCHAR(50) NULL,
age       INT          NULL,

pas d'entité: person_animals & person_role : tables de jointures

5: prédiction : l'application se lance normalement

2026-12-03T11:16:39.318+01:00  INFO 16964 --- [bestioles] [  restartedMain] .s.b.d.c.l.DockerComposeLifecycleManager : Using Docker Compose file /home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/docker-compose.yml
2026-12-03T11:16:39.861+01:00  INFO 16964 --- [bestioles] [  restartedMain] .s.b.d.c.l.DockerComposeLifecycleManager : There are already Docker Compose services running, skipping startup
2026-12-03T11:16:41.916+01:00  INFO 16964 --- [bestioles] [  restartedMain] org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:32770/bestioles?user=bestioles&password=******** (MariaDB 12.3)
2026-12-03T11:16:43.835+01:00  INFO 16964 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 5.054 seconds (process running for 5.602)

7:
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.916 s
[INFO] Finished at: 2026-12-03T11:46:51+01:00
[INFO] ------------------------------------------------------------------------

8:  Schema validation: missing column [couleur] in table [animal]
## Approfondissement
9:
FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:32770/bestioles?user=bestioles&password=******** (MariaDB 12.3)

FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:32770/bestioles?user=bestioles&password=******** (MariaDB 12.3)

❯ docker compose port mariadb 3306
0.0.0.0:32770

écrire le port dans application.yaml ne serta rien car le port de sortie est fix (32770)

10:
❯ docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles \
-e "select version, description, checksum, installed_on, success from flyway_schema_history"

+---------+-------------+------------+---------------------+---------+
| version | description | checksum   | installed_on        | success |
+---------+-------------+------------+---------------------+---------+
| 1       | schema      |  798508587 | 2026-12-03 10:15:14 |       1 |
| 2       | donnees     | 1985602614 | 2026-12-03 10:15:14 |       1 |
+---------+-------------+------------+---------------------+---------+

l'écart s'explique car la date et l'heure de "installed on" est la date de création de la base de donnée. et un délalage horaire car calculé en UTC.

11:
2026-12-03T12:02:53.727+01:00  INFO 40150 --- [bestioles] [  restartedMain] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
Hibernate: alter table if exists animal add column couleur varchar(255)
Hibernate: alter table if exists animal modify column name varchar(255)
Hibernate: alter table if exists person modify column firstname varchar(255)
Hibernate: alter table if exists person modify column lastname varchar(255)
Hibernate: alter table if exists person modify column login varchar(255)
Hibernate: alter table if exists person modify column mdp varchar(255)
Hibernate: alter table if exists role modify column label varchar(255) not null

❯ docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles \
-e "show columns from animal; select id, name, color, couleur from animal limit 3"

+------------+--------------+------+-----+---------+----------------+
| Field      | Type         | Null | Key | Default | Extra          |
+------------+--------------+------+-----+---------+----------------+
| id         | int(11)      | NO   | PRI | NULL    | auto_increment |
| name       | varchar(255) | YES  |     | NULL    |                |
| sex        | varchar(1)   | NO   |     | NULL    |                |
| color      | varchar(50)  | YES  |     | NULL    |                |
| species_id | int(11)      | NO   | MUL | NULL    |                |
| couleur    | varchar(255) | YES  |     | NULL    |                |
+------------+--------------+------+-----+---------+----------------+
+----+---------+-------+---------+
| id | name    | color | couleur |
+----+---------+-------+---------+
|  1 | Rex     | Fauve | NULL    |
|  2 | Mia     | Noir  | NULL    |
|  3 | Caramel | Roux  | NULL    |
+----+---------+-------+---------+

depuis que le nom de la collone a changé, une nouvelle a été crée, toutes les informations de l'ancienne collone ne sont plus lu, les nouvelles modification seront mise sur la nouvelle collone.

12:
2026-12-03T12:09:32.021+01:00 ERROR 43787 --- [bestioles] [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Failed to initialize JPA EntityManagerFactory: Unable to build Hibernate SessionFactory  [persistence unit: default] ; nested exception is org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing table [animale]

public class Animale

la table Animale n'existe pas pour JPA, l'app crash


## Pour aller plus Loin:

prédiction: l'app ne crash pas car c'est un lien unidirectionnel

validate compare seulement, il ne regarde pas les données

# TP 05

| # | Méthode et arguments | Résultat affiché                                                                                                                                                                                                                                                                                                                                                                                                                                                             | SQL relevé dans le journal                                                                                                                                                                               |
|---| -------------------- |------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| 1 | SpeciesRepository.findFirstByCommonName("Chat") | Optional[Species{id=1, commonName='Chat', latinName='Felis silvestris catus'}]| select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ?|
| 2 |findByLatinNameContainingIgnoreCase(LUPUS)| [Species{id=2, commonName='Chien', latinName='Canis lupus familiaris'}]| select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where upper(s1_0.latin_name) like upper(?) escape '\\'|
| 3 |findByLastnameOrFirstname(Martin, Karim)| [Person{id=2, firstname='Lea', lastname='Martin', age=23, login='lmartin', mdp='{noop}a-remplacer', active=true}, Person{id=3, firstname='Karim', lastname='Benali', age=35, login='kbenali', mdp='{noop}a-remplacer', active=true}]| select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.lastname=? or p1_0.firstname=?|
| 4 |findByAgeGreaterThanEqual(30)| [Person{id=1, firstname='Henri', lastname='Lamarque', age=41, login='hlamarque', mdp='{noop}a-remplacer', active=true}, Person{id=3, firstname='Karim', lastname='Benali', age=35, login='kbenali', mdp='{noop}a-remplacer', active=true}]| select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age>=?|
| 5 |findByActiveTrue()| [Person{id=1, firstname='Henri', lastname='Lamarque', age=41, login='hlamarque', mdp='{noop}a-remplacer', active=true}, Person{id=2, firstname='Lea', lastname='Martin', age=23, login='lmartin', mdp='{noop}a-remplacer', active=true}, Person{id=3, firstname='Karim', lastname='Benali', age=35, login='kbenali', mdp='{noop}a-remplacer', active=true}, Person{id=4, firstname='Sofia', lastname='Rossi', age=27, login='srossi', mdp='{noop}a-remplacer', active=true}] | select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.active=true|
| 6 |AnimalRepository.findBySpecies(chat)| [Animal{id=2, name='Mia', sex=F, color='Noir', species=<lazy>}, Animal{id=4, name='Nala', sex=F, color='Tigré', species=<lazy>}, Animal{id=7, name='Tigrou', sex=M, color='Tigré', species=<lazy>}]| select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ? select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.species_id=? |
| 7 |findBySpeciesCommonName(Lapin)|[Animal{id=3, name='Caramel', sex=M, color='Roux', species=<lazy>}, Animal{id=6, name='Pomme', sex=F, color='Gris', species=<lazy>}]|select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?|
| 8 |findByColorIn([Roux, Gris])|[Animal{id=3, name='Caramel', sex=M, color='Roux', species=<lazy>}, Animal{id=6, name='Pomme', sex=F, color='Gris', species=<lazy>}]|select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.color in (?,?)|
| 9 |countBySex(F)| 3|select count(a1_0.id) from animal a1_0 where a1_0.sex=?|

7:
Prediction: l'application ne se lance pas
@Query("SELECT s FROM Species s ORDER BY s.common_Name")

```shell
Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
2026-12-04T11:36:10.106+01:00 ERROR 35612 --- [bestioles] [  restartedMain] o.s.boot.SpringApplication               : Application run failed

org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'demoRequetes' defined in file [/home/adrien/Nextcloud/Adrien/SDV/M1/Java/bestioles/target/classes/org/sebsy/bestioles/demo/DemoRequetes.class]: Unsatisfied dependency expressed through constructor parameter 0: Error creating bean with name 'speciesRepository' defined in org.sebsy.bestioles.repository.SpeciesRepository defined in @EnableJpaRepositories declared on DataJpaRepositoriesRegistrar.EnableJpaRepositoriesConfiguration: Query validation failed for 'SELECT s FROM Species s ORDER BY s.common_Name'
```



@Query(value = "SELECT * FROM animal WHERE nom LIKE CONCAT(:prefix, '%')", nativeQuery = true)

```shell
Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
2026-12-04T11:30:03.226+01:00 ERROR 32512 --- [bestioles] [  restartedMain] o.s.boot.SpringApplication               : Application run failed

org.springframework.dao.InvalidDataAccessResourceUsageException: JDBC exception executing SQL [(conn=114) Unknown column 'nom' in 'WHERE'] [SELECT * FROM animal WHERE nom LIKE CONCAT(?, '%')]; SQL [SELECT * FROM animal WHERE nom LIKE CONCAT(?, '%')]
```

la première est une erreur JPQL donc spring peut la voir, alors que l'autre est une erreur SQL, non gérrer par spring directement, donc on le vois a la compilation.

9:
prediction: l'application se lancera normalement

personRepository.findByLastname("Martin")
```shell
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.lastname=?
>>> findByLastname(String lastName) = [Person{id=2, firstname='Lea', lastname='Martin', age=23, login='lmartin', mdp='{noop}a-remplacer', active=true}]
```

10:

Ce qui les distingue : les deux textes sont identiques. La différence est dans le Java. Le nom de la méthode dérivée est long, et Spring en déduit la requête au démarrage. Avec @Query, on écrit le JPQL soi-même et on choisit le nom de la méthode.

Mon choix : je garderais la requête dérivée, parce qu'elle produit exactement le même SQL sans texte JPQL à maintenir, et qu'une faute de frappe dans un nom de propriété fait échouer le démarrage.


11:
```shell
Hibernate: select count(p1_0.id)>0 from person p1_0 join person_animals a1_0 on p1_0.id=a1_0.person_id join animal a1_1 on a1_1.id=a1_0.animals_id where a1_1.id=?
>>> aUnProprietaire(Mia) = true
```
12:
```shell
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where not exists(select p1_0.id from person p1_0 join person_animals a2_0 on p1_0.id=a2_0.person_id join animal a2_1 on a2_1.id=a2_0.animals_id where a2_1.id=a1_0.id)
>>> findSansProprietaire() = [Animal{id=3, name='Caramel', sex=M, color='Roux', species=<lazy>}]
```
pour aller plus loin:

findByLatinNameContainingIgnoreCase("%") = 0                    
│ findByCommonNameLike("%") =3 (Chat, Chien, Lapin)

- Requête dérivée: Spring Data traite l'argument comme du texte littéral. Il échappe le % en \%, puis ajoute un % de chaque côté pour Containing, ce qui donne %\%%. La requête cherche donc les noms latins qui contiennent un vrai caractère %. Aucun n'en contient, donc le résultat est vide.
- @Query avec LIKE :pattern : Spring Data ne modifie pas l'argument. Le % arrive tel quel dans le LIKE et sert de joker, donc toutes les espèces correspondent.


# TP 06

| # | Appel | Requêtes prédites | Requêtes relevées | Résultat                                                                                                |
|---|-------|-------------------|-------------------|---------------------------------------------------------------------------------------------------------|
| 1 | 40    | 2                 | 2                 | contenu=[Karim Benali (35), Lea Martin (23)] · pages=2 · total=3                                        |
| 2 | 60    | 1                 | 1                 | contenu=[Henri Lamarque (41), Lea Martin (23), Karim Benali (35), Sofia Rossi (27)] · pages=1 · total=4 |
| 3 |       | 2                 | 2                 | page 1 · taille=2 · lignes=2 · total=7 · pages=4 · suivante=true · [Nala, Oscar]                        |
| 4 | chat  | 1                 | 1                 | contenu=[Mia, Nala] · hasNext=true                                                                      |

| # | Appel                                                  | Taille de page | Valeur liée au limit |
|---|--------------------------------------------------------|----------------|----------------------|
| 1 | findByAgeLessThan(40, PageRequest.of(0, 2, …))         | 2              |2 (paramètre 2)|
| 2 | findByAgeLessThan(60, PageRequest.of(0, 10))           | 10             |10 (paramètre 2)|
| 3 | findBySpeciesCommonName("Chat", PageRequest.of(0, 2))  | 2              |3 (paramètre 2)|


À l' 4, la valeur est 3 et non 2 parce que la méthode rend un Slice. Un Slice n'a pas de total, donc Spring Data ne lance pas de count. Il doit pourtant renseigner hasNext(). Il demande
donc à la base une ligne de plus que la taille de page, soit 2 + 1 = 3. S'il en revient 3, il garde les 2 premières pour le contenu et la troisième sert seulement de témoin : hasNext() == true.
S'il en revient 2 ou moins, il n'y a pas de suite.


## Approfondissement

7:

```shell
Hibernate: select p1_0.firstname,p1_0.lastname from person p1_0 where p1_0.active=true
  >>> findByActiveTrue() = [Henri Lamarque, Lea Martin, Karim Benali, Sofia Rossi]
```
Colonnes lues : seulement firstname et lastname. Les colonnes id, age, login, mdp et active ne sont plus lues, alors que la version qui rendait des entités les ramenait toutes. active n'apparaît que dans le where.

8:
```shell
Hibernate: select s1_0.common_name,count(a1_0.id) from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id group by s1_0.common_name order by count(a1_0.id) desc

 >>> compterParEspece() = [ParEspece[espece=Chat, nombre=3], ParEspece[espece=Chien, nombre=2], ParEspece[espece=Lapin, nombre=2]]
```
count(a) est devenu count(a1_0.id). En JPQL, a désigne une entité, pas une colonne, et SQL ne sait pas compter une entité. Hibernate la remplace donc par sa clé primaire, a1_0.id.

9:

Ordre des ex æquo dans compterParEspece() : avec seulement `order by count(a) desc`, la requête ne garantit RIEN sur l'ordre de deux espèces qui ont le même nombre d'animaux (ici Chien et Lapin, 2 chacun). SQL ne promet un ordre que pour les clés citées dans `order by` ; entre ex æquo, la base renvoie les lignes dans l'ordre qui lui convient (plan d'exécution, index, version), qui peut changer sans que la requête change. L'ordre vu (Chien avant Lapin) était donc une coïncidence, pas une garantie.

Correction : ajouter une clé de départage, `order by count(a) desc, a.species.commonName`.

```shell
Hibernate: select s1_0.common_name,count(a1_0.id) from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id group by s1_0.common_name order by count(a1_0.id) desc,s1_0.common_name

 >>> compterParEspece() = [ParEspece[espece=Chat, nombre=3], ParEspece[espece=Chien, nombre=2], ParEspece[espece=Lapin, nombre=2]]
```
Désormais, à nombre égal, les espèces sont triées par nom croissant : l'ordre est total et toujours le même (Chien avant Lapin). La clé de départage doit être unique pour que l'ordre soit total ; commonName l'est ici car c'est aussi la clé du group by.

10:
Ça lève bien une LazyInitializationException. Voici ce qu'affiche le banc ( 5 de DemoPages) :

>>>  5 · findBySpeciesCommonName(Lapin) puis animal.getSpecies().getCommonName()
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?
lapins lus : 2
exception : org.hibernate.LazyInitializationException : Could not initialize proxy [org.sebsy.bestioles.model.Species#3] - no session

Ce qui se passe
- Requête : la requête n'a lu que les deux lapins, Caramel et Pomme. La jointure sur species filtre sur common_name, mais le select ne prend aucune colonne de species, sauf la clé étrangère
  species_id.
- Proxy : Animal.species est @ManyToOne(fetch = LAZY). Hibernate a donc mis dans chaque animal un proxy Species#3 construit à partir de ce seul species_id, sans interroger la table species.
- Session : getSpecies().getCommonName() demande à ce proxy de charger la ligne. La session fermée à la fin de l'appel du repository ne le permet plus, car il n'y a ni transaction ni
  open-in-view dans un ApplicationRunner. D'où no session.
- Boucle : l'exception tombe dès le premier lapin, donc aucun nom n'est affiché. Le try/catch entoure toute la boucle.
- Ligne unique : il n'y a qu'une seule ligne Hibernate:, parce que le chargement du proxy n'a pas pu partir.

Corrections possibles, non appliquées
- @Query avec join fetch a.species : un seul SQL ramène les deux tables.
- @EntityGraph(attributePaths = "species") : même effet sur la méthode dérivée.
- Transaction : un @Transactional autour de la lecture et de l'affichage garde la session ouverte, au prix d'une requête de plus par espèce différente.
- Projection : une interface ou un record qui ne lit que name et species.commonName.

11:

>>>  6 · findBySex(M) — @EntityGraph(species)
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id,s1_0.id,s1_0.common_name,s1_0.latin_name from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where a1_0.sex=?
Rex -> Chien
Caramel -> Lapin
Oscar -> Chien
Tigrou -> Chat

Requêtes comptées : 1. Les 4 mâles sont lus, et leur espèce s'affiche sans exception, alors que la même lecture sans @EntityGraph échouait à l' 5.

Ce qui fait la différence dans la liste des colonnes. Après a1_0.species_id viennent s1_0.id, s1_0.common_name, s1_0.latin_name. Ce sont les colonnes de species elles-mêmes. Hibernate les
ramène et construit l'espèce déjà initialisée dans chaque animal, au lieu d'un proxy vide.

Les requêtes de l' 5 et du TP 05 ont aussi une jointure sur species, mais leur select s'arrête à a1_0.species_id. Leur jointure ne servait qu'au where, et l'espèce restait un proxy <lazy>.

Votre prémisse ne correspond pas à ce que j'ai sous les yeux. Je n'ai pas trouvé de SQL de l' 10 qui joigne species. Celui de findBySex(F, PageRequest.of(0, 2)), affiché plus haut dans
cette conversation, ne contenait aucune jointure :
select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.sex=? limit ?
Cette variante ne charge pas l'espèce non plus. La jointure sur species était dans l' 11, findBySpeciesCommonName avec un tri sur species.commonName, et il n'y avait là aussi aucune
colonne de species dans le select. L' 10 de votre NOTES.md n'est peut-être pas celle que je vois, ou vous pensiez à la 11. Dites-moi laquelle, si c'est une autre.

Les deux findBySex coexistent sans conflit : celle-ci n'a qu'un paramètre, l'autre en a deux (Pageable en plus) et n'a pas de @EntityGraph.

12:

Page, Slice ou List ?

- Écran d'administration des personnes (« page 3 sur 12 ») : Page, car c'est le seul des trois qui connaît le total (getTotalPages()), et j'ai mesuré que ce total coûte une requête de plus, un `select count(...)` à côté du select avec `limit` (2 lignes `Hibernate:` à l' 1 de findByAgeLessThan(40, …), total=3, pages=2) ; ce coût est justifié puisque l'écran affiche le nombre de pages.
- Fil d'animaux de l'application mobile (la suite se charge en bas) : Slice, car il suffit de savoir s'il y a une suite (hasNext()), sans total : j'ai mesuré qu'il n'y a pas de `count` (1 seule ligne `Hibernate:` à l' 4) et que Spring Data lit une ligne de plus que la page (`limit` lié à 3 pour une page de 2) pour répondre à hasNext().
- Liste déroulante des espèces du formulaire d'ajout : List, car il n'y a que 3 espèces (Chat, Chien, Lapin), toutes nécessaires dans la liste, donc ni page, ni total, ni suite à calculer : une seule requête sans `limit` (comme `findAllOrderByCommonName()`, un `select` trié par nom, et `findAll(Pageable.unpaged())` n'ajoutait ni limit ni count à l' 9).


Pour aller plus loin:

>>>  1 · findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by(firstname)))
Hibernate: select ... from person p1_0 where p1_0.age<? order by p1_0.firstname limit ?
binding (1) <- [40]    binding (2) <- [3]
contenu=[Karim Benali (35), Lea Martin (23)] · hasNext=true

Requêtes : 1 au lieu de 2. Le select count(p1_0.id) ... a disparu. Le limit lié passe de 2 à 3 : Spring Data lit une ligne de plus que la page pour répondre à hasNext().

Ce qu'on ne peut plus afficher :
- Nombre total d'éléments : getTotalElements() n'existe plus sur un Slice. Il valait 3.
- Nombre de pages : getTotalPages() n'existe plus non plus. Il valait 2.

Le contenu reste identique. Il reste hasNext(), qui vaut true : il y a une personne de plus. Un écran « page 3 sur 12 » n'est donc plus possible avec ce type.

Pour que le banc compile, j'ai dû changer le type de la variable. Slice n'a pas getTotalPages(), donc la ligne affichée montre hasNext=true à la place de pages=2 · total=3.

L' 2 appelle la même méthode, donc elle est passée en Slice aussi. Elle affiche hasNext=false, et son limit lié est maintenant 11 au lieu de 10 : la même ligne de plus est lue. Là, il n'y
avait pas de count avant non plus, car la page n'était pas pleine.

J'ai aussi supprimé deux imports en double dans PersonRepository. Ils étaient déjà là avant mon changement, et ils n'empêchaient pas de compiler.

# TP 07

1:

❯ docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles \
-e "select (select count(*) from animal) animaux, (select count(*) from person) personnes, (select count(*) from person_animals) adoptions; select version, description, checksum, success from flyway_schema_history"

+---------+-----------+-----------+
| animaux | personnes | adoptions |
+---------+-----------+-----------+
|       7 |         4 |         7 |
+---------+-----------+-----------+
+---------+-------------+------------+---------+
| version | description | checksum   | success |
+---------+-------------+------------+---------+
| 1       | schema      |  798508587 |       1 |
| 2       | donnees     | 1985602614 |       1 |
+---------+-------------+------------+---------+

2:

❯ docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles \
-e "select (select count(*) from animal) animaux, (select count(*) from person) personnes, (select count(*) from person_animals) adoptions; select version, description, checksum, success from flyway_schema_history"
+---------+-----------+-----------+
| animaux | personnes | adoptions |
+---------+-----------+-----------+
|       7 |         4 |         7 |
+---------+-----------+-----------+
+---------+-------------+------------+---------+
| version | description | checksum   | success |
+---------+-------------+------------+---------+
| 1       | schema      |  798508587 |       1 |
| 2       | donnees     | 1985602614 |       1 |
| 3       | vaccination | 1359536394 |       1 |
+---------+-------------+------------+---------+

3:
Prediction: l'app crash car le checksum n'est pas bon


Message de Flyway

Caused by: org.flywaydb.core.api.exception.FlywayValidateException: Validate failed: Migrations have failed validation
Migration checksum mismatch for migration version 1
-> Applied to database : 798508587
-> Resolved locally    : 1812724636
Either revert the changes to the migration, or run repair to update the schema history.
Need more flexibility with validation rules? Learn more:
https://help.red-gate.com/help/flyway-cli12/help_11.aspx?topic=flyway-blog/older-posts/customize-validation-rules-with-ignoremigrationpatterns
Spring l'enveloppe dans BeanCreationException ... 'flywayInitializer'. Le contexte s'arrête avant Hibernate et avant Tomcat.

Pourquoi

Flyway enregistre un checksum par migration appliquée. Au démarrage, il recalcule celui du fichier local et compare. Ajouter la ligne vaccine DATE NULL à V1 a fait passer le checksum de
798508587 à 1812724636. Flyway considère alors qu'un historique déjà exécuté a été réécrit et s'arrête. Il ne regarde pas si le schéma obtenu serait équivalent.

Pourquoi l'idée du camarade est mauvaise

- Sur une base déjà migrée (la vôtre, la production), V1 ne se rejoue jamais. Le fichier modifié n'ajouterait rien, et l'application ne démarrerait plus.
- Les contournements sont flyway repair, qui réécrit le checksum en base, ou la destruction de la base. Le premier masque une modification qui n'a pas été appliquée. Le second perd les données.
- Pour obtenir un schéma de départ complet, une base neuve rejoue V1, V2 puis V3 et arrive au même état. La V3 est l'historique du changement et ne doit pas être fusionnée dans V1.

7:

| # | Opération | Prédiction : count après | Obtenu : count après, et message                                                                                                         |
| - | --------- |--------------------------|------------------------------------------------------------------------------------------------------------------------------------------|
| 1 | `deleteBy…("ROLE_ADMIN")` sans transaction | 2                        | === count 2 (après deleteByLabel(ROLE_ADMIN) direct, sans transaction) [Role{id=1, label='ROLE_EMPLOYE'}, Role{id=2, label='ROLE_USER'}] |
| 2 | `retirerEmployePuisEchouer()` | 1                        | === count 1 (après retirerEmployePuisEchouer()) [Role{id=2, label='ROLE_USER'}]                                                          |
| 3 | `retirerUserPuisPlanter()` | 1                        | count 1 (après retirerUserPuisPlanter()) [Role{id=2, label='ROLE_USER'}]                                                                 |
| 4 | `nettoyer()` | 1                        | === count 1 (après nettoyer()) [Role{id=2, label='ROLE_USER'}]                                                                           |

10:


| # | Appel | Résultat collé |
|---|-------|----------------|
| 1 | sans `@Modifying`, depuis le runner | `InvalidDataAccessApiUsageException : Query executed via 'getResultList()' or 'getSingleResult()' must be a 'select' query [UPDATE Animal a SET a.color = :nouvelle WHERE a.color = :ancienne]` |
| 2 | avec `@Modifying`, depuis le runner | `InvalidDataAccessApiUsageException : No active transaction for update or delete query` |
| 3 | avec `@Modifying`, dans `rayerLesTigres()` (transactionnelle) | `Hibernate: update animal a1_0 set color=? where a1_0.color=?` puis `lignes modifiées : 2` |

Une requête `UPDATE` en `@Query` exige `@Modifying` (sinon Spring Data la traite comme un `select`) et une transaction active (sinon Hibernate la refuse), et c'est seulement avec les deux qu'elle s'exécute en un seul ordre SQL et rend le nombre de lignes modifiées.

11:

Un `UPDATE` en masse s'exécute directement en base sans passer par le contexte de persistance, donc les entités déjà chargées gardent l'ancienne couleur, et `clearAutomatically = true` vide ce contexte après la requête pour que les lectures suivantes relisent la base au lieu de renvoyer des valeurs périmées.


12:

`AdoptionService.adopter(Integer personId, Integer animalId)` est `@Transactional` et ne rend rien : une méthode = un cas d'usage = une transaction. Il lit la personne et l'animal par leurs repositories, fait `person.getAnimals().add(animal)` sans `save` (l'entité gérée est enregistrée au commit), puis appelle `notifier.send(login, "Adoption de <nom> confirmée le dd/MM/yyyy")` avec la date de la `Clock`.

13:

`AdoptionServiceTest` reste sans Spring ni base : `PersonRepository` et `AnimalRepository` sont des `mock(...)` Mockito, le `Notifier` une lambda, la `Clock` fixée à 23:30 UTC le 31/12/2026 (00:30 le 01/01/2027 à Paris). Un test vérifie que l'animal a rejoint la personne et que `save` n'est jamais appelé ; l'autre que le destinataire est `hlamarque` et que le message est `Adoption de Caramel confirmée le 01/01/2027`. Résultat : `Tests run: 2, Failures: 0, Errors: 0`.

14:

Fragment du cours : `PersonRepositoryCustom` déclare `int desactiverSansAnimal()`, `PersonRepositoryCustomImpl` l'implémente avec l'`EntityManager` en une seule requête `UPDATE Person p SET p.active = false WHERE p.active = true AND p.animals IS EMPTY`, et `PersonRepository` étend `JpaRepository` et `PersonRepositoryCustom`. La classe d'implémentation n'a pas de `@Transactional` : la transaction vient de l'appelant.

15:

`RefugeService` (package `service`) a une méthode `@Transactional desactiverSansAnimal()` qui délègue au fragment.

16:

Prédiction : 1 personne désactivée (seul Henri n'a aucun animal dans V2), et 4 requêtes SQL pour `adopter(1, 3)` (select person, select animal, select person_animals, insert). Les deux sont justes. Lancement sur base neuve (`docker compose down -v`) en profil `adoption` :

```shell
>>> desactiverSansAnimal()
Hibernate: update person p1_0 set active=false where p1_0.active=true and not exists(select 1 from person_animals a1_0 where p1_0.id=a1_0.person_id)
>>> personnes désactivées : 1
>>> prénoms des personnes actives
Hibernate: select p1_0.firstname,p1_0.lastname from person p1_0 where p1_0.active=true
>>> [Lea, Karim, Sofia]
>>> adopter(1, 3)
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.id=?
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id,a1_0.vaccine from animal a1_0 where a1_0.id=?
Hibernate: select a1_0.person_id,a1_1.id,a1_1.color,a1_1.name,a1_1.sex,a1_1.species_id,a1_1.vaccine from person_animals a1_0 join animal a1_1 on a1_1.id=a1_0.animals_id where a1_0.person_id=?
INFO ... EmailNotifier : [e-mail] hlamarque <- Adoption de Caramel confirmée le 04/12/2026
Hibernate: insert into person_animals (person_id,animals_id) values (?,?)
>>> propriétaires de l'animal 3
>>> [Henri]
```

17:

La ligne du `Notifier` apparaît avant la ligne `insert` : l'insert n'est envoyé qu'au flush, au commit, après la fin de la méthode. Si le commit échouait, la personne aurait déjà reçu « Adoption confirmée » alors que la transaction serait annulée et que l'animal ne lui appartiendrait pas, et un message envoyé ne se reprend pas ; il faudrait notifier après le commit (par exemple avec un `@TransactionalEventListener` en `AFTER_COMMIT`).

18:

Sans `@Transactional` sur `RefugeService.desactiverSansAnimal()`, relancé en profil `adoption` sans remettre la base à zéro, l'application s'arrête dès la première  (l'annotation est remise ensuite) :

```shell
org.springframework.dao.InvalidDataAccessApiUsageException: No active transaction for update or delete query
Caused by: jakarta.persistence.TransactionRequiredException: No active transaction for update or delete query
```

Le fragment n'ouvre pas de transaction lui-même : un `UPDATE` en masse par l'`EntityManager` en exige une, que le service doit fournir.

## Pour aller plus loin tp 07:


8 (reprise de l'expérience `retirerEmployePuisEchouer()`) :

Pour rendre l' entièrement annulable sans changer le type de l'exception, l'annotation devient `@Transactional(rollbackFor = Exception.class)` : par défaut, Spring n'annule que sur `RuntimeException` et `Error`, et une `Exception` contrôlée provoquait un commit. Relancé sur une base neuve (`docker compose down -v`, profil `transactions`) :

```shell
=== count 3 (avant tout) [Role{id=3, label='ROLE_ADMIN'}, Role{id=1, label='ROLE_EMPLOYE'}, Role{id=2, label='ROLE_USER'}]
=== count 2 (après deleteByLabel(ROLE_ADMIN) direct, sans transaction) [Role{id=1, label='ROLE_EMPLOYE'}, Role{id=2, label='ROLE_USER'}]
>>> retirerEmployePuisEchouer()
  exception Exception : contrôle échoué
=== count 2 (après retirerEmployePuisEchouer()) [Role{id=1, label='ROLE_EMPLOYE'}, Role{id=2, label='ROLE_USER'}]
```

`ROLE_EMPLOYE` est toujours là après l'exception : la suppression est annulée, alors qu'avant le changement le `count` tombait à 1.


# TP 08

1:

❯ curl localhost:8081/
{
"_links" : {
"animals" : {
"href" : "http://localhost:8081/animals{?page,size,sort*}",
"templated" : true
},
"roles" : {
"href" : "http://localhost:8081/roles{?page,size,sort*}",
"templated" : true
},
"persons" : {
"href" : "http://localhost:8081/persons{?page,size,sort*}",
"templated" : true
},
"species" : {
"href" : "http://localhost:8081/species{?page,size,sort*}",
"templated" : true
},
"profile" : {
"href" : "http://localhost:8081/profile"
}
}
}⏎  

❯ curl localhost:8081/persons/3
{
"_links" : {
"self" : {
"href" : "http://localhost:8081/persons/3"
},
"person" : {
"href" : "http://localhost:8081/persons/3"
},
"animals" : {
"href" : "http://localhost:8081/persons/3/animals"
}
},
"active" : true,
"age" : 35,
"firstname" : "Karim",
"lastname" : "Benali",
"login" : "kbenali",
"mdp" : "{noop}a-remplacer"
}⏎   

champs qui ne devrais pas sortir:
"login" : "kbenali",
"mdp" : "{noop}a-remplacer"
vole de compte

6:

❯ curl localhost:8081/api/persons/3
{
"_links" : {
"self" : {
"href" : "http://localhost:8081/api/persons/3"
},
"person" : {
"href" : "http://localhost:8081/api/persons/3"
},
"animals" : {
"href" : "http://localhost:8081/api/persons/3/animals"
}
},
"active" : true,
"age" : 35,
"firstname" : "Karim",
"lastname" : "Benali",
"login" : "kbenali"
}⏎  

mdp a disparu

### Ce qui fuit encore


Sondes lancées le 2026-12-04 sur une instance locale (profil `dev`, port 8099). Les données modifiées ont été remises dans leur état d'origine après chaque essai.

1. **Le login de chaque personne est public (cours).** Un inconnu liste tous les comptes sans rien fournir.
   ```
   curl -s "localhost:8099/api/persons?size=1"
   ```
   → `200` : `"firstname" : "Henri", "lastname" : "Lamarque", "login" : "hlamarque"`

2. **N'importe qui peut modifier n'importe quelle personne (cours).** Il n'y a ni authentification ni vérification d'identité. Un `PATCH` anonyme change le login, l'âge et l'état du compte.
   ```
   curl -s -X PATCH localhost:8099/api/persons/3 -H 'Content-Type: application/json' \
        -d '{"login":"pirate","age":-5,"active":false}'
   ```
   → `200` : `"active" : false, "age" : -5, "firstname" : "Karim", "login" : "pirate"`. Le même appel avec `DELETE` ou `POST` fonctionne aussi : j'ai supprimé sans authentification l'animal de test que j'avais créé. Seul `mdp` résiste : un `PATCH {"mdp":...}` renvoie 200 mais ne change rien, parce que `@JsonIgnore` le retire de l'entrée.

3. **L'entité fait le contrat, et le contrat est faux (cours).** Le schéma que l'API publie est généré à partir de la classe `Animal`. Il décrit `vaccine` comme un `date-time` alors que la colonne est un `LocalDate`, et il annonce tous les champs comme modifiables.
   ```
   curl -s localhost:8099/api/profile/animaux -H 'Accept: application/schema+json'
   ```
   → `200` : `"vaccine" : { "format" : "date-time", "readOnly" : false, ... }`, `"sex" : { "enum" : [ "M", "F" ] ...}`

4. **Une URL mal formée sort en 500 au lieu de 400 (cours : la règle refusée qui devient 500).** Le client a fait une erreur et le serveur répond comme s'il était en panne.
   ```
   curl -s -w '\n[HTTP %{http_code}]\n' localhost:8099/api/animaux/abc
   ```
   → `500` : `{ "message" : "Unexpected failure during request processing!" }`. En comparaison, `/api/animaux/9999` répond correctement `404`.

5. **Les erreurs 500 donnent la pile Java complète à n'importe qui.** Elles révèlent les noms de classes, les versions de Spring et le chemin interne des appels.
   ```
   curl -s "localhost:8099/api/animaux/search/recolorer?ancienne=a&nouvelle=b"
   ```
   → `500` : `{"timestamp":"2026-12-04T15:54:23Z","status":500,"trace":"org.springframework.dao.InvalidDataAccessApiUsageException: No active transaction for update or delete query\n\tat org.springframework.orm.jpa.EntityManagerFactoryUtils...`

6. **Une requête qui modifie la base est exposée en `GET`.** `recolorer` est un `UPDATE` annoté `@Modifying`, mais Spring Data REST publie toutes les méthodes du repository, y compris celle-là, sous `/search/`. Ici l'appel plante parce qu'il n'y a pas de transaction (voir le point 5). Dès qu'on ajoute un `@Transactional`, un simple lien cliqué ou préchargé recolorera des animaux. La même liste publie aussi `findByNameStartingWithNative` (requête SQL native) et `findSansProprietaire`.
   ```
   curl -s localhost:8099/api/animaux/search | grep -o '"[a-zA-Z]*" : {'
   ```
   → `200` : `"recolorer"`, `"findByNameStartingWithNative"`, `"findSansProprietaire"`, `"trouverMalesCouleurConnue"`, ...

7. **L'application publie sa propre structure interne.** Le profil `dev` expose `/actuator/beans`. Sans authentification, on obtient la liste de tous les beans, leurs dépendances et les classes de configuration.
   ```
   curl -s localhost:8099/actuator/beans | head -c 150
   ```
   → `200` : `{"contexts":{"bestioles":{"beans":{"org.springframework.boot.servlet.autoconfigure.actuate.web.ServletEndpointManagementContextConfiguration":{...`

8. **Les règles du service d'adoption se contournent complètement.** `AdoptionService.adopter` est le seul code censé gérer les adoptions (notification, date). Mais la relation `animals` est aussi écrivable directement. Un seul `PUT` donne à Karim les 7 animaux du refuge, alors que `capacite-max` vaut 5 en `dev`. Aucune notification n'est envoyée.
   ```
   curl -s -w '[HTTP %{http_code}]' -X PUT localhost:8099/api/persons/3/animals \
        -H 'Content-Type: text/uri-list' --data-binary $'http://localhost:8099/api/animaux/1\n...\nhttp://localhost:8099/api/animaux/7'
   ```
   → `204`, puis `GET /api/persons/3/animals` renvoie `animaux/1 … animaux/7` (il n'en avait que 2 et 4 avant).

9. **Les données incohérentes sont acceptées.** Aucune validation ne porte sur les valeurs, seulement sur la structure. On peut créer un animal sans nom, avec une date de vaccin en 2999.
   ```
   curl -s -X POST localhost:8099/api/animaux -H 'Content-Type: application/json' \
        -d '{"name":"","sex":"M","vaccine":"2999-01-01","species":"/api/species/1"}'
   ```
   → `201` : `"name" : "", "vaccine" : "2999-01-01"`. L'âge `-5` du point 2 passe de la même façon.

10. **On ne peut plus créer de personne, et l'erreur n'explique pas pourquoi.** Le mot de passe est caché à la lecture et à l'écriture, mais la colonne `mdp` est `NOT NULL`. Tout `POST` échoue donc, même avec des données valides. Le message ne dit ni quelle colonne ni quelle règle.
    ```
    curl -s -w '[HTTP %{http_code}]' -X POST localhost:8099/api/persons \
         -H 'Content-Type: application/json' -d '{"firstname":"Test","lastname":"Inconnu","age":30,"login":"zz-probe"}'
    ```
    → `409` : `{ "message" : "Could not commit changes!" }`. La cause (`Column 'mdp' cannot be null`) n'apparaît que dans les logs du serveur. Un login déjà pris et un animal sans espèce donnent le même `409` et le même message, donc le client ne peut pas distinguer ces cas.


## Approfondissement-tp-08

9: prédiction: retour avec une size a 50

```shell
❯ curl "localhost:8081/api/persons?size=100"
{
  "_embedded" : {
    "persons" : [ {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/persons/1"
        },
        "person" : {
          "href" : "http://localhost:8081/api/persons/1"
        },
        "animals" : {
          "href" : "http://localhost:8081/api/persons/1/animals"
        }
      },
      "active" : true,
      "age" : 41,
      "firstname" : "Henri",
      "lastname" : "Lamarque",
      "login" : "hlamarque"
    }, {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/persons/2"
        },
        "person" : {
          "href" : "http://localhost:8081/api/persons/2"
        },
        "animals" : {
          "href" : "http://localhost:8081/api/persons/2/animals"
        }
      },
      "active" : true,
      "age" : 23,
      "firstname" : "Lea",
      "lastname" : "Martin",
      "login" : "lmartin"
    }, {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/persons/3"
        },
        "person" : {
          "href" : "http://localhost:8081/api/persons/3"
        },
        "animals" : {
          "href" : "http://localhost:8081/api/persons/3/animals"
        }
      },
      "active" : true,
      "age" : 35,
      "firstname" : "Karim",
      "lastname" : "Benali",
      "login" : "kbenali"
    }, {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/persons/4"
        },
        "person" : {
          "href" : "http://localhost:8081/api/persons/4"
        },
        "animals" : {
          "href" : "http://localhost:8081/api/persons/4/animals"
        }
      },
      "active" : true,
      "age" : 27,
      "firstname" : "Sofia",
      "lastname" : "Rossi",
      "login" : "srossi"
    } ]
  },
  "_links" : {
    "self" : {
      "href" : "http://localhost:8081/api/persons?page=0&size=50"
    },
    "profile" : {
      "href" : "http://localhost:8081/api/profile/persons"
    },
    "search" : {
      "href" : "http://localhost:8081/api/persons/search"
    }
  },
  "page" : {
    "number" : 0,
    "size" : 50,
    "totalElements" : 4,
    "totalPages" : 1
  }
}⏎  
```
10:

```shell
❯ curl localhost:8081/api/roles
{"timestamp":"2026-12-04T15:59:08.605Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource api/roles for request '/api/roles'.\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:890)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\n\tat java.base/java.lang.Thread.run(Thread.java:1527)\n","message":"No static resource api/roles.","path":"/api/roles"}⏎                 
```

11:

### Recherche `majeurs`

`findByAgeGreaterThanEqual` est exposée sous `/api/persons/search/majeurs`, avec le paramètre `age`. Son lien porte le même nom (`@RestResource(path = "majeurs", rel = "majeurs")` et `@Param("age")` dans `PersonRepository`). L'ancien chemin `/search/findByAgeGreaterThanEqual` répond maintenant 404.

```
curl localhost:8099/api/persons/search
```
→ `200`, recherches listées : `findByActiveTrue`, `findByAgeLessThan{?age,page,size,sort*}`, `findByLastname{?lastName}`, `majeurs{?age}`, `findByLastnameOrFirstname{?lastname,firstname}`, `findByAgeBetweenOrderByAge{?min,max}`, `findProprietairesDe{?animal}`

```
curl "localhost:8099/api/persons/search/majeurs?age=25"
```
→ `200`, prénoms rendus : Henri (41 ans), Karim (35 ans), Sofia (27 ans)

12:

`org.sebsy.bestioles.rest.RestConfig` est un `RepositoryRestConfigurer`. Il appelle `config.exposeIdsFor(Animal.class)`, donc `GET /api/animaux/1` contient `"id" : 1` dans le corps. Il désactive aussi `HttpMethod.DELETE` sur `Person` avec `getExposureConfiguration().forDomainType(Person.class).withItemExposure(...)`. Les tests ont tourné sur le port 8099.

```
curl -i -X DELETE localhost:8099/api/persons/4
```
```
HTTP/1.1 405 
Allow: HEAD,GET,OPTIONS,PUT,PATCH
Content-Length: 0
Date: Fri, 04 Dec 2026 16:04:31 GMT
```

**L'en-tête `Allow`.** Un 405 oblige le serveur à lister les méthodes que la ressource accepte : `GET` et `HEAD` pour lire, `OPTIONS` pour l'interroger, `PUT` pour la remplacer, `PATCH` pour la modifier en partie. `DELETE` n'y figure plus. La personne 4 est restée intacte (`GET` → 200).

**Prédiction : `DELETE /api/persons/99`.** J'avais prédit 405. Vérifié :

| Requête | Statut | Remarque |
|---|---|---|
| `DELETE /api/persons/99` | `405` | même `Allow` que pour la personne 4 |
| `GET /api/persons/99` | `404` | corps vide |

**Ce que Spring Data REST vérifie en premier.** Il vérifie si la méthode HTTP est permise pour ce type de ressource, d'après la configuration d'exposition. Cette vérification ne dépend pas de l'identifiant. Il ne cherche en base que si la méthode passe : le `GET` cherche la personne 99 et obtient 404, le `DELETE` s'arrête avant avec 405. Un 405 sur `/persons/{id}` ne dit donc rien sur l'existence de l'id, alors que le 404 du `GET` le dit.

14:

`AnimalResume` (package `org.sebsy.bestioles.rest`) est la projection d'extrait des animaux : une interface `@Projection` avec `name` et `espece` (`@Value("#{target.species.commonName}")`). `AnimalRepository` la déclare avec `excerptProjection = AnimalResume.class`. Tests sur le port 8099.

`GET /api/animaux` avant et après (7 animaux, 200 les deux fois) :

| | Avant | Après |
|---|---|---|
| Champs par animal | `color`, `id`, `name`, `sex`, `vaccine` | `name`, `espece` |
| Exemple (animal 1) | `"color":"Fauve","id":1,"name":"Rex","sex":"M","vaccine":null` | `"espece":"Chien","name":"Rex"` |
| Lien `animal` | `/api/animaux/1` | `/api/animaux/1{?projection}` (`templated: true`) |
| Taille | 3329 o | environ 3,2 ko |

Le gain de taille est faible, parce que `_links` pèse presque autant que les champs retirés.

Ce qui change moins qu'on croit :
- `GET /api/animaux/1` renvoie toujours tous les champs : l'extrait ne s'applique qu'aux listes. Pour l'avoir sur une ressource seule, il faut `?projection=animalResume`.
- Le nom de la projection est `animalResume`. Mon `@Projection(name = "resume")` n'avait aucun effet (`?projection=resume` rendait l'animal complet), donc je l'ai retiré.
- `species` est `LAZY` et `open-in-view` est à `false`, mais aucune exception ne sort. Une liste déclenche 3 requêtes `select … from species`, pas 7.

15:



```shell
curl -i -X POST localhost:8081/api/animaux -H 'Content-Type: application/json' \
     -d '{"name":"Biscotte","sex":"F","species":"/api/species/3"}'
```
```
HTTP/1.1 201 
Location: http://localhost:8081/api/animaux/9
Content-Type: application/vnd.hal+json
```
```json
{
  "_links" : {
    "self" : {
      "href" : "http://localhost:8081/api/animaux/9"
    },
    "animal" : {
      "href" : "http://localhost:8081/api/animaux/9{?projection}",
      "templated" : true
    },
    "species" : {
      "href" : "http://localhost:8081/api/animaux/9/species"
    }
  },
  "color" : null,
  "id" : 9,
  "name" : "Biscotte",
  "sex" : "F",
  "vaccine" : null
}
```

16:

```shell
curl -i -X PATCH localhost:8081/api/animaux/5 -H 'Content-Type: application/json' \
     -d '{"color":"Noir et blanc"}'
```
→ `200`, `"name" : "Oscar"`, `"color" : "Noir et blanc"`

Prédiction pour le `PUT` : les champs absents du corps passent à `null`, et la base refuse si une colonne obligatoire est touchée.

```shell
curl -i -X PUT localhost:8081/api/animaux/5 -H 'Content-Type: application/json' \
     -d '{"color":"Noir et blanc"}'
```
→ `409` : `{ "message" : "Could not commit changes!" }`

Relecture : `GET /api/animaux/5` → `200`, `"name" : "Oscar"`, `"sex" : "M"`, `"color" : "Noir et blanc"`, espèce toujours `Chien`.

Explication : le `PUT` remplace toute la ressource, donc `name`, absent du corps, devient `null`. La colonne est `NOT NULL`, et le log serveur le dit : `Column 'name' cannot be null`. La transaction est annulée, donc rien n'est écrit. La couleur lue vient du `PATCH` précédent, pas du `PUT`.

17:

```shell
curl localhost:8081/api/persons/3/animals
```
Avant (200) : Nala (`/api/animaux/4`), Mia (`/api/animaux/2`).

```json
{
  "_embedded" : {
    "animaux" : [
      {
        "_links" : {
          "self" : {
            "href" : "http://localhost:8081/api/animaux/4"
          },
          "animal" : {
            "href" : "http://localhost:8081/api/animaux/4{?projection}",
            "templated" : true
          },
          "species" : {
            "href" : "http://localhost:8081/api/animaux/4/species"
          }
        },
        "espece" : "Chat",
        "name" : "Nala"
      },
      {
        "_links" : {
          "self" : {
            "href" : "http://localhost:8081/api/animaux/2"
          },
          "animal" : {
            "href" : "http://localhost:8081/api/animaux/2{?projection}",
            "templated" : true
          },
          "species" : {
            "href" : "http://localhost:8081/api/animaux/2/species"
          }
        },
        "espece" : "Chat",
        "name" : "Mia"
      }
    ]
  },
  "_links" : {
    "self" : {
      "href" : "http://localhost:8081/api/persons/3/animals"
    }
  }
}
```

```shell
curl -i -X POST localhost:8081/api/persons/3/animals -H 'Content-Type: text/uri-list' \
     --data-binary 'http://localhost:8081/api/animaux/3'
```
→ `204`, sans corps.

Après (200) : Caramel (`/api/animaux/3`), Mia (`/api/animaux/2`), Nala (`/api/animaux/4`).

```json
{
  "_embedded" : {
    "animaux" : [ {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/animaux/3"
        },
        "animal" : {
          "href" : "http://localhost:8081/api/animaux/3{?projection}",
          "templated" : true
        },
        "species" : {
          "href" : "http://localhost:8081/api/animaux/3/species"
        }
      },
      "espece" : "Lapin",
      "name" : "Caramel"
    }, {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/animaux/4"
        },
        "animal" : {
          "href" : "http://localhost:8081/api/animaux/4{?projection}",
          "templated" : true
        },
        "species" : {
          "href" : "http://localhost:8081/api/animaux/4/species"
        }
      },
      "espece" : "Chat",
      "name" : "Nala"
    }, {
      "_links" : {
        "self" : {
          "href" : "http://localhost:8081/api/animaux/2"
        },
        "animal" : {
          "href" : "http://localhost:8081/api/animaux/2{?projection}",
          "templated" : true
        },
        "species" : {
          "href" : "http://localhost:8081/api/animaux/2/species"
        }
      },
      "espece" : "Chat",
      "name" : "Mia"
    } ]
  },
  "_links" : {
    "self" : {
      "href" : "http://localhost:8081/api/persons/3/animals"
    }
  }
}
```

Le `POST` ajoute à la collection, alors qu'un `PUT` l'aurait remplacée.

18:

`AnimalEvents` (package `org.sebsy.bestioles.rest`) est un `@RepositoryEventHandler` avec une méthode `@HandleBeforeCreate` : un nom absent ou blanc lève `IllegalArgumentException("Un animal a un nom")`.

```shell
curl -i -X POST localhost:8081/api/animaux -H 'Content-Type: application/json' -d '{"name":""}'
```
```
HTTP/1.1 500 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Mon, 07 Dec 2026 08:42:59 GMT
Connection: close

{
  "message" : "Unexpected failure during request processing!"
}
```

Journal :
```
2026-12-07T09:42:59.494+01:00  WARN 17305 --- [bestioles] [nio-8081-exec-3] o.s.d.r.w.RepositoryRestExceptionHandler : Unexpected failure during request processing!

java.lang.IllegalArgumentException: Un animal a un nom
	at org.sebsy.bestioles.rest.AnimalEvents.verifierNom(AnimalEvents.java:15)
```

**Pourquoi 500.** Spring Data REST ne sait pas qu'une `IllegalArgumentException` est ici une règle métier refusée. Son `RepositoryRestExceptionHandler` la range parmi les pannes imprévues et répond 500, avec un message générique : « Un animal a un nom » reste dans le journal. La faute vient du client, qui devrait recevoir un 400.

**Prédiction : `PATCH /api/animaux/1` avec `{"name":""}`** → `200`, le nom vide est accepté, parce que `@HandleBeforeCreate` ne se déclenche qu'à la création. Une modification déclenche `BeforeSave`.

Vérifié : `200`, puis `GET /api/animaux/1` → `200`, `"name" : ""` (c'était « Rex »). La règle se contourne donc : on crée l'animal avec un nom, puis on l'efface. Pour la fermer, il faudrait aussi annoter la méthode avec `@HandleBeforeSave`. J'ai remis « Rex » après l'essai.

## Pour aller plus loin tp 08

Dépendance `org.springframework.data:spring-data-rest-hal-explorer` ajoutée au `pom.xml`, sans version (Spring Boot choisit la 5.2.0). Test sur le port 8099, le 8081 étant occupé.

```shell
curl -i localhost:8099/api -H 'Accept: text/html'
```
```
HTTP/1.1 302 
Location: http://localhost:8099/api/explorer/index.html#uri=/api
Content-Language: fr-FR
Content-Length: 0
Date: Mon, 07 Dec 2026 08:45:55 GMT
```

Un client qui demande du HTML est redirigé vers l'explorateur (`200`, `text/html`). Sans cet en-tête, `/api` répond toujours en `application/vnd.hal+json`.

Chemin des liens jusqu'aux animaux d'une personne : `/api` → `persons` → `/api/persons/2` → `animals` (`/api/persons/2/animals`) : Rex (Chien), Mia (Chat).

## TP 09

### Pourquoi `modifier` ne fait pas de `save` ( 2)

`modifier` est `@Transactional` et l'animal chargé par `findById` est une entité gérée. À la validation de la transaction, Hibernate compare son état à celui du chargement et écrit lui-même l'`update` (*dirty checking*). Un `save` n'ajouterait rien.

### 4 : cohabitation avec Spring Data REST

Prédiction, écrite avant de lancer : l'application démarre. Le contrôleur passe avant Data REST sur les URL qu'il déclare.

| Requête | Qui répond | Réponse attendue |
|---|---|---|
| `GET /api/animaux/1` | `AnimalController` | `200`, un `AnimalDto` |
| `GET /api/animaux?page=0&size=2` | `AnimalController` | `200`, tous les animaux (pagination ignorée) |
| `GET /api/animaux/search` | `AnimalController` (`/{id}`) | `400`, `search` n'est pas un entier |
| `GET /api` | Data REST | `200`, les liens |
| `PATCH /api/persons/3` | Data REST | `200`, le login devient `pirate` |

Obtenu : conforme à la prédiction sur les cinq lignes.

`GET /api/animaux/1` → `200`
```
{"id":1,"name":"Rex","sex":"M","color":"Fauve","espece":"Chien"}
```
`GET /api/animaux?page=0&size=2` → `200`, les 7 animaux
```
[{"id":3,"name":"Caramel","sex":"M","color":"Roux","espece":"Lapin"},{"id":2,"name":"Mia","sex":"F","color":"Noir","espece":"Chat"},…
```
`GET /api/animaux/search` → `400`
```
{"timestamp":"2026-12-07T08:53:30.720Z","status":400,"error":"Bad Request","trace":"org.springframework.web.method.annotation.MethodArgumentTypeMismatchException: Method parameter 'id': Failed to convert value of type 'java.lang.String' to required type 'java.lang.Integer'; …
```
`GET /api` → `200`
```
{
  "_links" : {
    "persons" : {
      "href" : "http://localhost:8099/api/persons{?page,size,sort*}",
      "templated" : true
    }, …
```
`PATCH /api/persons/3` → `200`
```
{
  …
  "firstname" : "Karim",
  "lastname" : "Benali",
  "login" : "pirate",
  …
```

Conclusion : le client a deux API mélangées sous `/api`, avec des formats différents, et c'est l'URL qui décide laquelle répond. Tout ce que les contrôleurs ne redéfinissent pas reste ouvert par Data REST : n'importe qui peut encore changer le login de Karim.

(Tests sur le port 8099, le 8081 étant occupé.)

###  5 : `detection-strategy=annotated`

`GET /api` → `200`
```
{
  "_links" : {
    "animaux" : {
      "href" : "http://localhost:8099/api/animaux{?page,size,sort*,projection}",
      "templated" : true
    },
    "profile" : {
      "href" : "http://localhost:8099/api/profile"
    }
  }
}
```
`GET /api/persons/2` → `404`
```
{"timestamp":"2026-12-07T08:53:47.578Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource api/persons/2 for request '/api/persons/2'.…
```
`GET /api/profile` → `200`
```
{
  "_links" : {
    "self" : {
      "href" : "http://localhost:8099/api/profile"
    },
    "animaux" : {
      "href" : "http://localhost:8099/api/profile/animaux"
    }
  }
}
```

###  6 : retrait de Spring Data REST

`./mvnw clean compile`, juste après le retrait des deux dépendances : **9 erreurs de compilation dans 6 fichiers** (`AnimalRepository`, `PersonRepository`, `RoleRepository`, `AnimalEvents`, `AnimalResume`, `RestConfig`). J'ai aussi retiré le bloc `spring.data.rest` de `application.yaml`.

La règle « un animal a un nom » vit maintenant dans `AnimalForm` (`@NotBlank` sur `name`), appliquée par `@Valid` au `POST` et au `PUT` : un nom vide reçoit `400`.

Le retrait vaut mieux que `annotated`, parce que cette stratégie laisse `AnimalRepository` exporté : ses recherches et ses écritures non couvertes par le contrôleur (`PATCH`) resteraient publiques et contourneraient `AnimalForm`. Elle publie aussi toujours `/api` et `/api/profile`. Sans Data REST, seules les URL écrites dans les contrôleurs existent.

###  7 : les codes

Base neuve (`docker compose down -v`). Prédiction écrite avant d'exécuter :

| Requête | Prédit | Obtenu |
|---|---|---|
| `GET /api/animaux/1` | `200` | `200` |
| `POST /api/animaux` (Filou) | `201` | `201` |
| `DELETE /api/animaux/<Filou>` | `204` | `204` |
| `GET /api/animaux/99` | `404` | `404` |
| `DELETE /api/animaux/99` | `404` | `404` |
| `DELETE /api/animaux/1` | `500` | `500` |

`POST` de Filou :
```
HTTP/1.1 201 
Location: http://localhost:8099/api/animaux/8
Content-Type: application/json

{"id":8,"name":"Filou","sex":"M","color":"Gris","espece":"Chien"}
```

**La réponse qui contredit encore le cours : `DELETE /api/animaux/1` → `500` au lieu de `409`.** Rex est adopté par Léa, donc la clé étrangère de `person_animals` refuse la suppression et la `DataIntegrityViolationException` remonte telle quelle. Elle attend le TP 10, où un `@RestControllerAdvice` la traduira en `409` avec un `ProblemDetail`.

`DELETE /api/animaux/99` répond bien `404` parce que `supprimer` charge l'animal avant de le supprimer : `deleteById` seul ignore un id inconnu et le contrôleur aurait répondu `204`.

## Approfondissement-tp-09

Tests sur le port 8099, le 8081 étant occupé.

###  9 : `GET` naïf

Prédiction : `500`. Jackson sérialise l'entité hors transaction et touche `animals`, chargée en `LAZY`.

Obtenu : `500`
```
"message":"Could not write JSON: Cannot lazily initialize collection of role 'org.sebsy.bestioles.model.Person.animals' with key '2' (no session)"
```

###  10 : `PUT` naïf

Prédiction : l'`UPDATE` écrit toutes les colonnes (`active`, `age`, `firstname`, `lastname`, `login`, `mdp`). La base le refuse sur `login`, qui est `NOT NULL`.

Obtenu, sans `login` : `500`
```
"message":"could not execute statement [(conn=84) Column 'login' cannot be null] [update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?]; SQL [update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?]; constraint [login]"
```
```
Hibernate: update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?
```
Avec `"login":"lmartin"` : `500`
```
"message":"could not execute statement [(conn=84) Column 'mdp' cannot be null] [update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?]; SQL [update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?]; constraint [mdp]"
```

**Ce que `save` aurait fait.** Avant l'`update`, Hibernate exécute deux requêtes :
```
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.id=?
Hibernate: select a1_0.person_id,a1_1.id,a1_1.color,a1_1.name,a1_1.sex,a1_1.species_id,a1_1.vaccine from person_animals a1_0 join animal a1_1 on a1_1.id=a1_0.animals_id where a1_0.person_id=?
```
Comme le corps porte un `id`, `save` fait un `merge` : il charge la personne et ses adoptions, puis recopie **tout** l'objet reçu par-dessus. Sans refus de la base :
- le compte : `mdp` effacé (`@JsonIgnore` l'écarte aussi à la lecture du corps), et `login` effacé s'il n'est pas envoyé ;
- `active` : remis à `true`, la valeur par défaut du champ, donc un compte désactivé serait réactivé ;
- les adoptions : `animals` vaut un ensemble vide, donc les lignes de Léa dans `person_animals` (Rex et Mia) seraient supprimées. C'est pour comparer et remplacer cette collection qu'Hibernate la charge.

La base est restée intacte après les deux essais.

###  11 : correction

`PUT /api/personnes/2` avec `"age":25` → `200`
```
{"id":2,"firstname":"Lea","lastname":"Martin","age":25,"animaux":["Mia","Rex"]}
```
```
Hibernate: update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?
```
```
id	login	mdp	active	age
2	lmartin	{noop}a-remplacer	1	25
person_id	animals_id
2	1
2	2
```

La ligne `update` est **identique** à celle de l' 10 : Hibernate écrit toujours toutes les colonnes. La différence est dans les valeurs. `modifier` part de l'entité chargée en base et ne change que le prénom, le nom et l'âge : `login`, `mdp` et `active` sont réécrits avec leur valeur actuelle, et `animals` n'est pas touché, donc `person_animals` non plus.

Dans `PersonForm`, `age` est `@NotNull` pour qu'un `PUT` qui l'oublie soit refusé au lieu de l'effacer.

## Pour aller plus loin tp 09

`Person` est annotée `@DynamicUpdate`. Test sur le port 8099.

Léa avait déjà 25 ans : rejouer le même `PUT` répond `200` sans aucun `update`, puisque rien ne change. J'ai donc remis 23, puis rejoué `"age":25` → `200` :

```
sans @DynamicUpdate : Hibernate: update person set active=?,age=?,firstname=?,lastname=?,login=?,mdp=? where id=?
avec @DynamicUpdate : Hibernate: update person set age=? where id=?
```

Login, mot de passe, `active` et adoptions sont intacts. Les deux `select` qui précèdent sont les mêmes qu'à l' 11.

**Ce qu'on y gagne.** Seules les colonnes modifiées sont écrites. Le journal montre ce qui a vraiment changé, et si une autre transaction désactive le compte pendant ce `PUT`, on ne réécrit plus l'ancienne valeur de `active` par-dessus.

**Ce qu'on y perd.** Hibernate doit construire la requête à chaque écriture au lieu de la préparer une fois au démarrage. Les requêtes varient selon les champs modifiés, donc le cache des requêtes préparées et les écritures par lots servent moins. Et ce n'est pas un contrôle de concurrence : deux modifications de la même colonne s'écrasent toujours (il faudrait `@Version`).

## tp-10

###  1 : `problemdetails.enabled`

Prédiction : `application/problem+json` pour le `POST` invalide, `application/json` pour `GET /api/animaux/99`.

Obtenu, conforme :
```
HTTP/1.1 400
Content-Type: application/problem+json

{"detail":"Invalid request content.","status":400,"title":"Bad Request"}
```
```
HTTP/1.1 404
Content-Type: application/json

{"timestamp":"2026-12-07T09:05:32.667Z","status":404,"error":"Not Found","trace":"org.sebsy.bestioles.service.AnimalNotFoundException: Aucun animal d'identifiant 99…
```

La propriété ajoute un gestionnaire (un `ResponseEntityExceptionHandler`) qui ne connaît que les exceptions de Spring MVC, dont celle de `@Valid`. `AnimalNotFoundException` est à nous : `@ResponseStatus` fixe son code, puis la réponse passe par `/error`, qui garde l'ancien format.

###  2 : `ApiErrors`

`curl -i localhost:8081/api/animaux/99`
```
HTTP/1.1 404
Content-Type: application/problem+json

{"detail":"Aucun animal d'identifiant 99","status":404,"title":"Animal introuvable","type":"https://bestioles.sebsy.org/erreurs/animal-introuvable"}
```

Les exceptions n'ont plus de `@ResponseStatus` : le service ne parle plus de HTTP, la traduction est dans la couche web.

###  3 : le `400`

`Accept-Language: fr`
```
HTTP/1.1 400
Content-Type: application/problem+json

{"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"name":"ne doit pas être vide","sex":"ne doit pas être nul"}}
```
`Accept-Language: en`
```
HTTP/1.1 400
Content-Type: application/problem+json

{"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"name":"must not be blank","sex":"must not be null"}}
```
Sans en-tête
```
HTTP/1.1 400
Content-Type: application/problem+json

{"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"name":"ne doit pas être vide","sex":"ne doit pas être nul"}}
```

Sans en-tête, la langue est celle de la **JVM du serveur**, qui reprend celle de ma machine (`fr_FR.UTF-8`). Vérifié en relançant avec `-Duser.language=en -Duser.country=US` : la même requête répond `must not be blank`. La réponse dépend donc de la machine qui héberge l'application (`spring.web.locale` permet de fixer ce défaut).

Seuls les messages de validation suivent la langue demandée : `title` est écrit en dur en français, et `detail` reste le texte anglais de Spring.

###  4 : le `409`

`DELETE /api/animaux/1`
```
HTTP/1.1 409
Content-Type: application/problem+json

{"detail":"Impossible de supprimer Rex : cet animal a au moins un propriétaire","status":409,"title":"Animal adopté","type":"https://bestioles.sebsy.org/erreurs/animal-adopte"}
```
`DELETE /api/animaux/3`
```
HTTP/1.1 204
```

**Table interrogée :** `person_animals` (par `aUnProprietaire`, jointe à `person`).

**Pourquoi ne pas attraper l'erreur de clé étrangère :**
- `DataIntegrityViolationException` couvre toutes les contraintes (login en double, colonne `NOT NULL`…) : répondre « Animal adopté » à chacune serait faux ;
- elle ne donne pas le nom de l'animal, et son message expose du SQL ;
- elle n'arrive qu'à l'écriture, alors que le refus doit la précéder ;
- la règle dépendrait du schéma : avec un `ON DELETE CASCADE`, l'adoption serait effacée sans erreur.

La clé étrangère reste le dernier filet : une adoption enregistrée entre la vérification et la suppression donnerait encore un `500`.

## Approfondissement-tp-10

###  6 : les contraintes

Mon `PersonForm` du TP 09 portait déjà `@NotBlank`, `@Size(max = 50)` et `@PositiveOrZero`. Prédiction avec ce code : `400` aux deux `PUT`, Léa intacte. Obtenu, conforme (`detail` joue le rôle du `message`) :
```
400 {"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"lastname":"la taille doit être comprise entre 0 et 50"}}
400 {"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"age":"doit être supérieur ou égal à 0","firstname":"ne doit pas être vide"}}
GET {"id":2,"firstname":"Lea","lastname":"Martin","age":23,"animaux":["Mia","Rex"]}
```

Pour voir ce qui se passe sans contraintes, je les ai retirées le temps d'un essai :
- premier `PUT` : `500`, `"message":"could not execute statement [(conn=5) Data too long for column 'lastname' at row 1] [update person set lastname=? where id=?]; SQL [update person set lastname=? where id=?]"`
- second `PUT` : `200`, sans message ; `GET` renvoie `{"id":2,"firstname":"","lastname":"Martin","age":-5,"animaux":["Mia","Rex"]}`

La base arrête un nom trop long (par un `500`), mais accepte un prénom vide et un âge négatif.

###  7 : alignement sur `V1__schema.sql`

- `firstname`, `lastname` (`VARCHAR(50) NOT NULL`) : `@NotBlank @Size(max = 50)`.
- `age` (`INT NULL`) : `@Min(0) @Max(130)`, et plus de `@NotNull`. Conséquence : un `PUT` sans `age` efface l'âge, ce qui est le sens d'un remplacement complet.
- `AnimalForm` respecte déjà la règle (`name`, `sex`, `species_id` obligatoires, `color` facultative, longueurs de 50) : inchangé.

Base neuve (`docker compose down -v`), les deux `PUT` rejoués répondent `400` (mêmes corps que ci-dessus) et Léa est intacte :
```
{"id":2,"firstname":"Lea","lastname":"Martin","age":23,"animaux":["Mia","Rex"]}
```
Bornes : `age` 131 → `400`, 130 → `200`, absent → `200` avec `"age":null`.

###  8 : le `400` par défaut (commit `b0542b7`)

Lancé avec `./mvnw clean spring-boot:run` : sans `clean`, `target/` garderait `ApiErrors.class`.

Avec les propriétés de devtools :
```
HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Mon, 07 Dec 2026 09:08:49 GMT
Connection: close

{"timestamp":"2026-12-07T09:08:49.124Z","status":400,"error":"Bad Request","trace":"org.springframework.web.bind.MethodArgumentNotValidException: Validation failed for argument [0] in public org.springframework.http.ResponseEntity<org.sebsy.bestioles.service.AnimalDto> org.sebsy.bestioles.web.AnimalController.creer(org.sebsy.bestioles.service.AnimalForm) with 2 errors: [Field error in object 'animalForm' on field 'sex': rejected value [null]; codes [NotNull.animalForm.sex,NotNull.sex,NotNull.org.sebsy.bestioles.model.Sex,NotNull]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [animalForm.sex,sex]; arguments []; default message [sex]]; default message [ne doit pas être nul]] [Field error in object 'animalForm' on field 'name': rejected value []; codes [NotBlank.animalForm.name,NotBlank.name,NotBlank.java.lang.String,NotBlank]; arguments [org.springframework.context.support.DefaultMessageSourceResolvable: codes [animalForm.name,name]; arguments []; default message [name]]; default message [ne doit pas être vide]] \n\tat org.springframework.web.servlet.mvc.method.annotation.RequestResponseBodyMethodProcessor.resolveArgument(RequestResponseBodyMethodProcessor.java:164)\n\tat org.springframework.web.method.support.HandlerMethodArgumentResolverComposite.resolveArgument(HandlerMethodArgumentResolverComposite.java:122)\n\tat org.springframework.web.method.support.InvocableHandlerMethod.getMethodArgumentValues(InvocableHandlerMethod.java:224)\n\tat org.springframework.web.method.support.InvocableHandlerMethod.invokeForRequest(InvocableHandlerMethod.java:174)\n\tat org.springframework.web.servlet.mvc.method.annotation.ServletInvocableHandlerMethod.invokeAndHandle(ServletInvocableHandlerMethod.java:117)\n\tat org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.invokeHandlerMethod(RequestMappingHandlerAdapter.java:938)\n\tat org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.handleInternal(RequestMappingHandlerAdapter.java:857)\n\tat org.springframework.web.servlet.mvc.method.AbstractHandlerMethodAdapter.handle(AbstractHandlerMethodAdapter.java:86)\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\n\tat org.springframework.web.servlet.FrameworkServlet.doPost(FrameworkServlet.java:913)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:649)\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\n\tat java.base/java.lang.Thread.run(Thread.java:1527)\n","message":"Validation failed for object='animalForm'. Error count: 2","errors":[{"objectName":"animalForm","field":"sex","rejectedValue":null,"codes":["NotNull.animalForm.sex","NotNull.sex","NotNull.org.sebsy.bestioles.model.Sex","NotNull"],"arguments":[{"arguments":null,"code":"sex","codes":["animalForm.sex","sex"],"defaultMessage":"sex"}],"bindingFailure":false,"code":"NotNull","defaultMessage":"ne doit pas être nul"},{"objectName":"animalForm","field":"name","rejectedValue":"","codes":["NotBlank.animalForm.name","NotBlank.name","NotBlank.java.lang.String","NotBlank"],"arguments":[{"arguments":null,"code":"name","codes":["animalForm.name","name"],"defaultMessage":"name"}],"bindingFailure":false,"code":"NotBlank","defaultMessage":"ne doit pas être vide"}],"path":"/api/animaux"}
```

Avec `--spring.devtools.add-properties=false` :
```
HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Mon, 07 Dec 2026 09:09:02 GMT
Connection: close

{"timestamp":"2026-12-07T09:09:02.391Z","status":400,"error":"Bad Request","path":"/api/animaux"}
```

**Différence :** devtools force l'inclusion de la trace, du message et du détail des erreurs dans la réponse, ce que Spring Boot n'inclut pas par défaut.

En production, le client verra la **seconde** : devtools est désactivé quand on lance le jar. Il ne saura donc pas quel champ est fautif, d'où l'intérêt d'`ApiErrors`.

###  9 : retrait de `problemdetails.enabled`

Prédiction : rien ne change. Obtenu, conforme :
```
400 application/problem+json {"detail":"Invalid request content.","status":400,"title":"Données invalides","erreurs":{"name":"ne doit pas être vide","sex":"ne doit pas être nul"}}
404 application/problem+json {"detail":"Aucun animal d'identifiant 99","status":404,"title":"Animal introuvable","type":"https://bestioles.sebsy.org/erreurs/animal-introuvable"}
```
La propriété sert seulement à créer un `ResponseEntityExceptionHandler` par défaut, et seulement s'il n'en existe pas déjà un. `ApiErrors` en est un : il traite les exceptions de Spring MVC, et ses `@ExceptionHandler` traitent les nôtres.

###  10 : `"sex":"X"`

Prédiction : `400` sans `erreurs`. Obtenu :
```
HTTP/1.1 400
Content-Type: application/problem+json

{"detail":"Failed to read request","status":400,"title":"Bad Request"}
```
Jackson ne peut pas convertir `"X"` en `Sex` (`M` ou `F`) et lève `HttpMessageNotReadableException`. L'`AnimalForm` n'est jamais construit, donc `@Valid` ne s'exécute pas et `handleMethodArgumentNotValid`, seul à ajouter `erreurs`, n'est pas appelé.

## Pour aller plus loin tp 10

### Espèce inconnue (`"especeId":99`)

Avant correction : `500`. Au `POST`, la clé étrangère `fk_animal_species` refuse l'`insert` (`DataIntegrityViolationException`). Au `PUT`, c'est la lecture du proxy qui échoue (`EntityNotFoundException`).

**Code proposé : `422`.** Le JSON est lisible et respecte les contraintes, mais il désigne une espèce qui n'existe pas. Ce n'est pas une panne du serveur (`500`), ni une URL introuvable (`404` : `/api/animaux` existe), ni un conflit avec l'état de l'animal (`409`). Un `400` se défendrait, `422` est plus précis.

**Implémentation :** `appliquer` vérifie `species.existsById` avant toute écriture et lève `EspeceInconnueException`, traduite par `ApiErrors`. `getReferenceById` est conservé pour le cas normal.

```
HTTP/1.1 422
Content-Type: application/problem+json

{"detail":"Aucune espèce d'identifiant 99","status":422,"title":"Espèce inconnue","type":"https://bestioles.sebsy.org/erreurs/espece-inconnue"}
```
Même réponse au `PUT`. Un animal **et** une espèce inconnus donnent `404`, l'animal étant chargé d'abord.

**Coût :** une requête de plus dans un `POST` normal.
```
Hibernate: select count(*) from species s1_0 where s1_0.id=?
Hibernate: insert into animal (color,name,sex,species_id,vaccine) values (?,?,?,?,?)
Hibernate: select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.id=?
```
Le dernier `select` vient d'`AnimalDto`, qui lit le nom de l'espèce à travers le proxy.

## TP 11

###  1 : le starter seul

- Prédiction : `curl` → `401`, navigateur → formulaire de connexion, `/actuator/health` → `200`. Conforme.
- Navigateur (Zen) : page « Please sign in » avec les champs *Username* et *Password*.

```
curl -i localhost:8081/api/animaux/1                      HTTP/1.1 401
curl -i -u user:<mdp généré> localhost:8081/api/animaux/1 HTTP/1.1 200
curl -i localhost:8081/actuator/health                    HTTP/1.1 200
```

###  2 : les hachages

- Prédiction : les deux lignes `lea-2026` diffèrent (sel aléatoire). Conforme.
- Seule la troisième partie (sel puis hachage) diffère ; `{bcrypt}` et `$2a$10$` sont identiques.
- `lmartin` peut se connecter avec l'une comme avec l'autre (vérifié : `200` aussi avec la seconde).

```
{bcrypt}$2a$10$xrwMj.D0bh1BUQS5Wd/J7uHgjsDbmdW530CS1PqQXaoqvZK7so9/S
{bcrypt}$2a$10$KvgAHsCl0MrGgfRyFDtv7OA8iRy4XOO3BdJQm5.i63T.nwxP5IlVK
{bcrypt}$2a$10$PaQfiAmvWxTMQjSaxnHXyeVDC.84A6aw1hnGEbjiMqlmAhk2OzdKC
{bcrypt}$2a$10$VM86ctllz.cptivFugcBxOE9JWToQghYIFwlT8pGF/ZmZPPXb8KQm
{bcrypt}$2a$10$FCIQqnT9HzanxVxqjdXTiuXm99PZSmuzkJWYlH2xIhSsaaBZN.MhK
```

###  8 : le tableau

| # | Requête | attendu | obtenu | après |
| - | ------- | ------- | ------ | ----- |
| a | `curl -i -u lmartin:lea-2026 localhost:8081/api/moi/animaux` | 200 | 200 | 200 |
| b | `curl -i -u lmartin:faux localhost:8081/api/moi/animaux` | 401 | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` |
| c | `curl -i -u srossi:sofia-2026 localhost:8081/api/moi/animaux` | 401 | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` |
| d | `curl -i localhost:8081/api/animaux/1` | 200 | 200 | 200 |
| e | `curl -i localhost:8081/api/moi/animaux` | 401 | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` |
| f | `POST /api/animaux` par `lmartin` | 401 (CSRF) | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 403 |
| g | `POST /api/animaux` par `hlamarque` | 401 (CSRF) | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 201 |
| h | `curl -i -X DELETE localhost:8081/api/animaux/3` | 401 | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` |
| i | `PUT /api/personnes/3` par `kbenali` | 401 (CSRF) | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` | 403 |

###  9 : la correction

- Ligne ajoutée dans `SecurityConfig` : `.csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))`.
- `Authorization` est posé par le client (`curl -u`) à chaque requête ; aucun cookie n'authentifie. Réserve : un navigateur qui a mémorisé un accès Basic le renvoie seul.
- Écart : aucun sur « attendu ». Le `401` de `g` cache un `403` du CSRF, renvoyé vers `/error` en anonyme.

Journal de `g` avant correction :
```
FilterChainProxy        : Securing POST /api/animaux
CsrfFilter              : Invalid CSRF token found for http://localhost:8081/api/animaux
AccessDeniedHandlerImpl : Responding with 403 status code
FilterChainProxy        : Securing GET /error
AnonymousAuthenticationFilter : Set SecurityContextHolder to anonymous SecurityContext
DelegatingAuthenticationEntryPoint : No match found. Using default entry point ...BasicAuthenticationEntryPoint
```

###  11 : ce que le serveur sait

- Prédiction : `BadCredentialsException` pour `b`, `DisabledException` pour `c` et `srossi:faux`. Conforme.
- La réponse est identique les trois fois (`401`, mêmes en-têtes, corps vide) ; le journal distingue le mauvais mot de passe du compte désactivé.
- Pour `srossi:faux`, le journal note les deux défauts (désactivé, puis mot de passe faux), mais l'exception reste `DisabledException`.

```
b  lmartin:faux       org.springframework.security.authentication.BadCredentialsException: Les identifications sont erronées
c  srossi:sofia-2026  org.springframework.security.authentication.DisabledException: Le compte utilisateur est désactivé
   srossi:faux        org.springframework.security.authentication.DisabledException: Le compte utilisateur est désactivé
```

## Pour aller plus loin tp 11

### Les en-têtes ajoutés

Une réponse du TP 10 ne portait que `Content-Type`, `Content-Length` (ou `Transfer-Encoding`) et `Date`. Le `200` de l'étape 1 ajoute :

| En-tête | D'après la diapo « Des en-têtes de sécurité » |
| ------- | --------------------------------------------- |
| `X-Content-Type-Options: nosniff` | contre le navigateur qui devine un type et exécute un fichier comme script |
| `X-Frame-Options: DENY` | contre le clickjacking : la page chargée dans un cadre invisible |
| `Cache-Control: no-cache, no-store, max-age=0, must-revalidate` | contre une réponse privée gardée dans un cache partagé |
| `X-XSS-Protection: 0` | désactive un filtre de navigateur obsolète, qui créait des failles |
| `Pragma: no-cache`, `Expires: 0` | pas cités par la diapo ; même rôle que `Cache-Control`, pour les anciens caches |

### Le coût de BCrypt

`Mesurer.java` (hors du projet), un appel de chauffe avant chaque mesure, trois passages sur un i5-1135G7 :

```
coût 10 : 189 ms   107 ms   104 ms
coût 12 : 651 ms   366 ms   369 ms
coût 14 : 1411 ms  1612 ms  1502 ms
```

**Je retiens le coût 10** (le défaut, déjà en place). En Basic, le mot de passe accompagne chaque requête et il n'y a pas de session : le serveur refait un calcul BCrypt à **chaque requête authentifiée**, soit environ 105 ms de processeur ici. Au coût 12 ce serait environ 370 ms, au coût 14 environ 1,5 s. Un coût plus élevé ralentit davantage un attaquant, mais se justifierait surtout si le mot de passe n'était vérifié qu'à la connexion (jeton JWT ensuite).

## TP 12

###  1 : ce que les URL ne disent pas

- Prédiction : `200` sur les animaux de Karim comme sur les siens. Conforme.
- Règle qui a répondu : `.anyRequest().authenticated()` (`/api/personnes/{id}` ne couvre pas `/{login}/animaux`).
- À comparer : le nom du compte authentifié (`authentication.name`) et le `{login}` demandé.

```
curl -i -u lmartin:lea-2026 localhost:8081/api/personnes/kbenali/animaux   HTTP/1.1 200
curl -i -u lmartin:lea-2026 localhost:8081/api/personnes/lmartin/animaux   HTTP/1.1 200
```

###  2 : la règle sur le service

| Requête | Compte | attendu | obtenu |
| ------- | ------ | ------- | ------ |
| `/api/personnes/kbenali/animaux` | `lmartin` | 403, `application/json` par défaut, pas un `ProblemDetail` | 403, `application/json` |
| `/api/personnes/kbenali/animaux` | `hlamarque` | 200 | 200 |
| `/api/personnes/lmartin/animaux` | `lmartin` | 200 | 200 |
| `/api/personnes/inconnu/animaux` | `hlamarque` | 404 | 404 |
| `/api/personnes/inconnu/animaux` | `lmartin` | 403 | 403 |

- Première ligne : classe nommée `org.springframework.security.authorization.AuthorizationDeniedException`. `ApiErrors` ne la traite pas, d'où le format par défaut.
- Si Léa recevait `404` comme Henri, elle apprendrait que le login `inconnu` n'existe pas, et pourrait ainsi trouver les logins qui existent.

```
{"timestamp":"2026-12-07T09:35:47.193Z","status":403,"error":"Forbidden","trace":"org.springframework.security.authorization.AuthorizationDeniedException: Access Denied\n\tat org.springframework.security.authorization.method.ThrowingMethodAuthorizationDeniedHandler.handleDeniedInvocation(…
```

###  3 : une API sans session

- Prédiction : seul `Set-Cookie` disparaît. Conforme.
- En-tête disparu : `Set-Cookie: JSESSIONID=…`.

Avant :
```
HTTP/1.1 401 
Set-Cookie: JSESSIONID=CE7DFB71FC2D45D2F2AF63D2DC6B619B; Path=/; HttpOnly
WWW-Authenticate: Basic realm="Realm", charset="UTF-8"
X-Content-Type-Options: nosniff
X-XSS-Protection: 0
Cache-Control: no-cache, no-store, max-age=0, must-revalidate
Pragma: no-cache
Expires: 0
X-Frame-Options: DENY
Content-Length: 0
Date: Mon, 07 Dec 2026 09:35:48 GMT
```
Après `STATELESS` :
```
HTTP/1.1 401 
WWW-Authenticate: Basic realm="Realm", charset="UTF-8"
X-Content-Type-Options: nosniff
X-XSS-Protection: 0
Cache-Control: no-cache, no-store, max-age=0, must-revalidate
Pragma: no-cache
Expires: 0
X-Frame-Options: DENY
Content-Length: 0
Date: Mon, 07 Dec 2026 09:36:14 GMT
```

###  5 : le vocabulaire des rôles

- Prédiction : `403`, puis `200`, puis refus de démarrer. Conforme aux trois essais.
- Convention retenue : les rôles en base portent le préfixe (`ROLE_ADMIN`) et le code écrit `hasRole('ADMIN')`, sans préfixe.

```
@PreAuthorize hasAuthority('ADMIN')    HTTP/1.1 403  (AuthorizationDeniedException: Access Denied)
@PreAuthorize hasRole('ROLE_ADMIN')    HTTP/1.1 200  [{"id":2,"name":"Mia",…},{"id":4,"name":"Nala",…}]
SecurityConfig hasRole("ROLE_ADMIN")   pas de démarrage :
java.lang.IllegalArgumentException: ROLE_ADMIN should not start with ROLE_ since ROLE_ is automatically prepended when using hasAnyRole. Consider using hasAnyAuthority instead.
```

###  6 : deux règles pour une suppression

- Prédiction : la règle par URL répond (sans trace) ; sans elle, la règle par méthode (avec trace). Conforme, Caramel toujours là.
- Le corps de l'URL n'a que `message` et `path` : le filtre refuse avant le contrôleur. Celui de la méthode nomme `AuthorizationDeniedException` (trace ajoutée par devtools).
- La règle par méthode protège `supprimer` quel que soit l'appelant (autre route, autre code), même si une règle d'URL est oubliée.

Avec la règle par URL :
```
HTTP/1.1 403 
Content-Type: application/json
{"timestamp":"2026-12-07T09:41:29.214Z","status":403,"error":"Forbidden","message":"Forbidden","path":"/api/animaux/3"}
```
Sans `/api/animaux/**` dans la règle `ROLE_ADMIN` (remise ensuite) :
```
HTTP/1.1 403 
Content-Type: application/json
{"timestamp":"2026-12-07T09:41:55.555Z","status":403,"error":"Forbidden","trace":"org.springframework.security.authorization.AuthorizationDeniedException: Access Denied\n\tat org.springframework.security.authorization.method.ThrowingMethodAuthorizationDeniedHandler.handleDeniedInvocation(ThrowingMethodAuthorizationDeniedHandler.…
```

## Pour aller plus loin tp 12

### Qui peut enregistrer une adoption

Règle posée sur `AdoptionService.adopter` :
```java
@PreAuthorize("hasAnyRole('EMPLOYE', 'ADMIN')")
```

**Aujourd'hui, seul `hlamarque` le pourrait**, grâce à `ROLE_ADMIN`. Aucun compte n'a `ROLE_EMPLOYE` : le rôle existe dans la table `role`, mais `V4` ne l'attribue à personne. Et comme `adopter` n'a aucune route, personne ne peut le faire par l'API.

Vérifié par un test temporaire : `hlamarque` et un employé simulé passent, `lmartin` et `kbenali` reçoivent `AccessDeniedException`.

La règle vaut aussi hors requête web : `DemoAdoption` (profil `adoption`) appelle `adopter` au démarrage sans utilisateur connecté. Elle prend désormais l'identité d'un employé le temps de cet appel.

## TP 13

###  3 : la claim `roles`

- Prédiction : `ROLE_USER` et aussi `FACTOR_PASSWORD`, ajouté par Spring Security 7. Conforme.
- Retiré : `FACTOR_PASSWORD`, qui note le facteur d'authentification et n'est pas un rôle (filtre sur le préfixe `ROLE_`).

Avant (longueur, en-tête, charge utile) :
```
510
{"alg":"RS256"}
{"iss":"bestioles","sub":"lmartin","exp":1796641416,"iat":1796637816,"roles":["ROLE_USER","FACTOR_PASSWORD"]}
```
Après :
```
486
{"alg":"RS256"}
{"iss":"bestioles","sub":"lmartin","exp":1796641448,"iat":1796637848,"roles":["ROLE_USER"]}
```

###  4 : le tableau

| # | Requête | attendu | obtenu |
| - | ------- | ------- | ------ |
| a | `curl -i localhost:8081/api/moi/animaux` | 401, `Bearer` | 401 `WWW-Authenticate: Bearer resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"` |
| b | `curl -i -H "Authorization: Bearer $TOKEN" localhost:8081/api/moi/animaux` | 200 | 200 |
| c | `DELETE /api/animaux/3` avec le jeton de Léa | 403, `Bearer error="insufficient_scope"` | 403 `WWW-Authenticate: Bearer error="insufficient_scope", error_description="The request requires higher privileges than provided by the access token.", error_uri="https://tools.ietf.org/html/rfc6750#section-3.1"` |
| d | `/api/personnes/kbenali/animaux` avec le jeton de Léa | 403, `Bearer error="insufficient_scope"` | 403 `WWW-Authenticate: Bearer error="insufficient_scope", error_description="The request requires higher privileges than provided by the access token.", error_uri="https://tools.ietf.org/html/rfc6750#section-3.1"` |
| e | `DELETE /api/animaux/3` avec le jeton d'Henri | 204 | 204 |
| f | `curl -i -u lmartin:lea-2026 localhost:8081/api/moi/animaux` | 401, `Bearer` | 401 `WWW-Authenticate: Bearer resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"` |
| g | `curl -i -X POST localhost:8081/token` | 401, `Basic` et aussi `Bearer` | 401 `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` `WWW-Authenticate: Bearer resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"` |

- `f` : la chaîne `@Order(1)` ne lit plus `Authorization: Basic`, seulement `Bearer`.

###  5 : la réponse trop bavarde

- `g` annonçait `Basic` et `Bearer` (prévu). Le second passage, vers `/error`, est traité par la chaîne `@Order(1)`.
- Ligne ajoutée dans cette chaîne : `.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()`.

Journal avant correction :
```
o.s.security.web.FilterChainProxy        : Securing POST /token
o.s.s.w.a.AnonymousAuthenticationFilter  : Set SecurityContextHolder to anonymous SecurityContext
s.w.a.DelegatingAuthenticationEntryPoint : Trying to match using RequestHeaderRequestMatcher [expectedHeaderName=X-Requested-With, expectedHeaderValue=XMLHttpRequest]
s.w.a.DelegatingAuthenticationEntryPoint : No match found. Using default entry point org.springframework.security.web.authentication.www.BasicAuthenticationEntryPoint@1abe36c4
o.s.security.web.FilterChainProxy        : Securing GET /error
o.s.s.w.a.AnonymousAuthenticationFilter  : Set SecurityContextHolder to anonymous SecurityContext
```
Après correction :
```
HTTP/1.1 401 
WWW-Authenticate: Basic realm="Realm", charset="UTF-8"
```

###  6 : la durée de vie

- Durée : **1 h** (`DUREE` dans `TokenController`). Un compte désactivé à 9 h garde l'accès jusqu'à **10 h au plus tard** (plus la tolérance d'horloge par défaut, 60 s).
- Mot de passe redemandé environ **8 fois** par journée de 8 h. Je garde 1 h : un compromis acceptable pour un refuge.

###  8 : l'URL annoncée

- `/.well-known/oauth-protected-resource` répond `200` alors qu'aucune règle ne l'ouvre.
- Filtre qui la sert : `OAuth2ProtectedResourceMetadataFilter`, placé avant `AuthorizationFilter` : il répond sans que les règles soient consultées.

```
HTTP/1.1 200 
Content-Type: application/json
{"resource":"http://localhost:8081","bearer_methods_supported":["header"],"tls_client_certificate_bound_access_tokens":true}
```

###  9 : le jeton falsifié

- Prédiction : `401`, `invalid_token` (signature invalide). Conforme, Oscar est toujours là.
- La signature couvre l'en-tête et la charge utile : en changeant `roles`, la signature de Léa ne correspond plus, et sans la clé privée on ne peut pas en refaire une.

Charge utile falsifiée :
```
{"iss":"bestioles","sub":"lmartin","exp":1796641998,"iat":1796638398,"roles":["ROLE_USER","ROLE_ADMIN"]}
```
`DELETE /api/animaux/5` avec ce jeton :
```
HTTP/1.1 401 
WWW-Authenticate: Bearer error="invalid_token", error_description="An error occurred while attempting to decode the Jwt: Signed JWT rejected: Invalid signature", error_uri="https://tools.ietf.org/html/rfc6750#section-3.1", resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"
```

###  10 : après un redémarrage

- Prédiction : le jeton d'avant l'arrêt est refusé. Conforme (`200` avant, `401` après, base inchangée).
- `JwtConfig` génère une nouvelle paire RSA à chaque démarrage : la nouvelle clé publique ne vérifie pas une signature faite avec l'ancienne clé privée.

```
HTTP/1.1 401 
WWW-Authenticate: Bearer error="invalid_token", error_description="An error occurred while attempting to decode the Jwt: Signed JWT rejected: Invalid signature", error_uri="https://tools.ietf.org/html/rfc6750#section-3.1", resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"
```

## Pour aller plus loin tp 13

### La durée de vie réelle d'un jeton

Prédiction : avec `DUREE` à 5 secondes, `200` après 10 s et `401` après 70 s. Conforme.

Après 10 s (expiré depuis 5 s) :
```
HTTP/1.1 200 
[{"id":2,"name":"Mia","sex":"F","color":"Noir","espece":"Chat"},{"id":1,"name":"Rex","sex":"M","color":"Fauve","espece":"Chien"}]
```
Après 70 s (expiré depuis 65 s) :
```
HTTP/1.1 401 
WWW-Authenticate: Bearer error="invalid_token", error_description="An error occurred while attempting to decode the Jwt: Jwt expired at 2026-12-07T10:19:26Z", error_uri="https://tools.ietf.org/html/rfc6750#section-3.1", resource_metadata="http://localhost:8081/.well-known/oauth-protected-resource"
```

**Conclusion :** un jeton vit plus longtemps que son `exp`. Spring Security tolère par défaut **60 secondes** d'écart d'horloge (`JwtTimestampValidator`), donc la durée réelle est la durée choisie plus environ une minute. Négligeable sur 1 h, mais pas sur 5 s.

La durée est remise à **1 h**, le choix de l'étape 6.
