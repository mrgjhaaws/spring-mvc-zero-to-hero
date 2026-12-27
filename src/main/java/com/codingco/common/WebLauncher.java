package com.codingco.common;

import java.io.File;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

/** Starts an embedded Tomcat for one web step: WebLauncher step04 */
public class WebLauncher {
    public static void main(String[] args) throws Exception {
        String step = args.length > 0 ? args[0] : "step04";
        int port = Integer.parseInt(System.getProperty("port", "8080"));
        File webapp = new File("webapps/" + step).getAbsoluteFile();
        if (!webapp.isDirectory()) {
            throw new IllegalArgumentException("Run from the project root. Not found: " + webapp);
        }

        Tomcat tomcat = new Tomcat();
        tomcat.setBaseDir(new File("target/tomcat/" + step).getAbsolutePath());
        tomcat.setPort(port);
        tomcat.getConnector(); // creates the HTTP connector

        Context context = tomcat.addWebapp("", webapp.getPath());
        context.setParentClassLoader(WebLauncher.class.getClassLoader());

        tomcat.start();
        System.out.println("Open http://localhost:" + port + "/");
        tomcat.getServer().await();
    }
}
