# Java web projects

I started with small servlets and then tried building shopping and login examples with JDBC, Hibernate and Spring. The folders are separate projects. To compare how the same kind of data gets loaded, start with [ShoppingWebApp](ShoppingWebApp/) and [ShoppingAppHibernate](ShoppingAppHibernate/).

## Running the examples

| Example | How to start |
| --- | --- |
| BrowserApp, FirstWebApp | Compile the servlet under src against your servlet API and deploy the web directory to Tomcat. |
| ShoppingWebApp, JSPTagLibraries | Import as dynamic web projects and run on a Jakarta-compatible Tomcat server. |
| ShoppingAppHibernate, SpringMVCProject | Run `mvn package` in the module, then deploy the WAR. |
| RestSpringBoot, SpringBootHibernateProject, SpringBootRepositoryAOPProject | From the nested bootProject1 directory run `sh mvnw spring-boot:run`. |

## MySQL setup

For the database examples, create a local `shoppingapp` database and a dedicated user. Check the SQL queries or entity mappings for the tables you need. There's no database dump in the repo.

Set the credentials in the process that starts your server. In Bash I use this so the password doesn't go into the command history.

```bash
export DB_USER=shopping_demo
read -rsp "MySQL password: " DB_PASSWORD
echo
export DB_PASSWORD
```

In Eclipse, add the same variables to your Tomcat or Java launch configuration and restart the server. The example login in `SpringBootRepositoryAOPProject` and the sample bean in `SpringBootHibernateProject` use a separate `DEMO_PASSWORD`.

Check each module's `pom.xml` for its Java version. These are classroom exercises. Keep them local and use test data only.
