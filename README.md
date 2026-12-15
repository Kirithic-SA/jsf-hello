# jsf-hello

Simple JSF 4.0 + PrimeFaces page that asks for a user name and shows a greeting.
No database. Built with Ant. Java 17, Tomcat 10.1, Eclipse.

## 1. Dependencies (automatic)

`build.xml` downloads the jars (PrimeFaces, Mojarra, Weld, JSTL) from Maven Central into
`WebContent/WEB-INF/lib` using Ant's `<get>` task. Run `ant resolve`, or just `ant war`, which runs it first.
Jars already present are skipped. An internet connection is needed the first time.
To change a version, edit the `*.ver` properties near the top of `build.xml`.

## 2. Set your Tomcat path

Edit `build.properties`:

    tomcat.home=C:/apache-tomcat-10.1.62

## 3. Eclipse setup

Either:

- **File > New > Java Project from Existing Ant Buildfile**, pick `build.xml`, or
- Create a Java project from this folder, add `src` as the source folder, and add `servlet-api.jar` (from Tomcat's `lib`) plus all jars in `WebContent/WEB-INF/lib` to the build path.

Make sure the project JRE is **Java 17**.

## 4. Build and run

In Eclipse: right-click `build.xml` > Run As > Ant Build... > tick `war` (or `deploy`).

From a terminal (if Ant is installed):

    ant war        # creates dist/jsf-hello.war
    ant deploy     # also copies it to Tomcat's webapps

Start Tomcat and open: http://localhost:8080/jsf-hello/

## Layout

    build.xml
    build.properties
    src/com/example/bean/UserBean.java
    WebContent/index.xhtml
    WebContent/META-INF/context.xml
    WebContent/WEB-INF/{web.xml, faces-config.xml, beans.xml, lib/}
