# Java web applications

Independent exercises in Jakarta Servlets, JSP, JDBC, Hibernate, Spring MVC and Spring Boot. Each top-level directory contains one exercise.

## Local setup

Use a local MySQL instance with a disposable shoppingapp database and a dedicated user. Grant only the permissions the selected exercise needs. Supply credentials in the server process environment. For example in Bash:

```bash
export DB_USER=shopping_demo
read -rsp "MySQL password: " DB_PASSWORD
echo
export DB_PASSWORD
```

In Eclipse, set the same variables in the Tomcat or Java launch configuration. Restart the server after changing them. The sample login in SpringBootRepositoryAOPProject and the sample bean in SpringBootHibernateProject use a separate DEMO_PASSWORD.

| Example | How to start |
| --- | --- |
| BrowserApp, FirstWebApp | Compile the servlet under src against your servlet API and deploy the web directory to Tomcat. |
| ShoppingWebApp, JSPTagLibraries | Import as dynamic web projects and run on a Jakarta-compatible Tomcat server. |
| ShoppingAppHibernate, SpringMVCProject | Run `mvn package` in the module, then deploy the WAR. |
| RestSpringBoot, SpringBootHibernateProject, SpringBootRepositoryAOPProject | From the nested bootProject1 directory run `sh mvnw spring-boot:run`. |

Check the selected module's pom.xml for its Java version and the entity mappings or SQL statements for required tables. A complete database dump is not included. Use synthetic data only. These are classroom examples with simplified authentication, unsuitable for real accounts or public deployment.
