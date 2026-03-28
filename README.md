
The Spring Web MVC framework is beautifully engineered around a central coordinator: the DispatcherServlet.

Let’s pull back the curtain and look at how it starts up, how it loads your configuration, and how it uses its specialized team of beans to handle a request.

🏗️ Phase 1: How the DispatcherServlet Gets Registered
Before Spring can do anything, it has to hook into the standard Java Web/Servlet container (like Tomcat). In the old days, this was done in web.xml. Nowadays, it is usually done programmatically.

The Modern Way (Java Configuration)
When your web server starts up, it looks for classes that implement Servlet 3.0’s ServletContainerInitializer. Spring provides an implementation that searches for your code.

You create a class extending AbstractAnnotationConfigDispatcherServletInitializer.

Spring finds this class and automatically registers the DispatcherServlet into the Tomcat/Jetty context.

It maps it to the root path (/).

The Traditional Way (XML Configuration)
If you are using a web.xml file, you explicitly tell the servlet container to register it:

XML
<servlet>
    <servlet-name>dispatcher</servlet-name>
    <servlet-class>org.springframework.web.servlet.DispatcherServlet</servlet-class>
    <load-on-startup>1</load-on-startup>
</servlet>
<servlet-mapping>
    <servlet-name>dispatcher</servlet-name>
    <url-pattern>/</url-pattern>
</servlet-mapping>
📂 Phase 2: How spring-servlet.xml Gets Loaded
Once the Servlet container boots the DispatcherServlet, the servlet initializes its own private Spring IoC Container (the WebApplicationContext).

Naming Convention: By default, the DispatcherServlet looks for an XML file named after its <servlet-name>. If your servlet is named spring, it looks for /WEB-INF/spring-servlet.xml.

Context Creation: It creates a XmlWebApplicationContext, reads that XML file, and instantiates all the beans you defined inside it (like your @Controller beans, View Resolvers, etc.).

💡 Note: In modern Spring Boot, this XML loading is bypassed entirely. Spring Boot auto-configures the DispatcherServlet and uses Java @Configuration classes to create beans.

🧩 Phase 3: The "Special Beans" of Spring MVC
When DispatcherServlet starts up, it looks for specific "Special Beans" in its context to delegate heavy lifting. If it doesn't find them, it falls back to default implementations defined in a file inside the Spring JAR called DispatcherServlet.properties.

Here are the critical Special Beans that make Spring MVC work:

1. HandlerMapping
What it does: It maps an incoming HTTP request URL to a specific handler (a method inside your @Controller).

Default Contract: BeanNameUrlHandlerMapping and RequestMappingHandlerMapping (the one that reads @RequestMapping).

Analogy: The receptionist who tells you which office room to go to based on your appointment.

2. HandlerAdapter
What it does: HandlerMapping only finds the controller. The HandlerAdapter is the one that actually invokes/runs the controller method. It handles parsing the parameters and passing them to your method.

Default Contract: RequestMappingHandlerAdapter.

Analogy: The equipment adapter that lets a machine plug into a specific type of wall outlet.

3. HandlerExceptionResolver
What it does: Maps uncaught exceptions thrown by your controllers to specific HTTP error statuses or error views.

Default Contract: ExceptionHandlerExceptionResolver (processes @ExceptionHandler).

4. ViewResolver
What it does: Translates a logical view name returned by a controller (e.g., "home") into an actual physical view file (e.g., /WEB-INF/views/home.jsp).

Default Contract: InternalResourceViewResolver.

5. MultipartResolver
What it does: Parses file uploads (HTML multipart forms).

Default Contract: StandardServletMultipartResolver.

6. LocaleResolver & ThemeResolver
What it does: Resolves which language (Locale) or visual theme the user is requesting so the app can be internationalized.

🔄 Summary: The Internal Request Lifecycle
When a user hits your website, here is exactly what happens internally:

Request Arrives: The browser hits Tomcat, which passes the request to the DispatcherServlet.

Find the Controller: DispatcherServlet asks the HandlerMapping find the right @Controller method.

Run the Controller: DispatcherServlet uses the HandlerAdapter to run the method.

Get the Result: The controller method executes and returns a ModelAndView (the data + the name of the UI page).

Resolve the View: DispatcherServlet asks the ViewResolver to find the physical HTML/JSP page.

Render: The view renders the data and sends standard HTML back to the browser.


==================================================
Project Structure :

my-first-spring-web-mvc-app-j14/
│
├── src/main/java/com/app/controller
│       └── UserController.java
│
├── src/main/java/com/app/model
│       └── User.java
│
├── src/main/webapp/WEB-INF/
│       ├── web.xml
│       ├── spring-servlet.xml
│       └── views/
│            ├── hello.jsp
│
├── pom.xml


