# Step 0: Setup

1. Install **JDK 17 or 21** and **Maven 3.9+**.
2. Check both: `java -version` and `mvn -version`.
3. Install VS Code, then the **Extension Pack for Java** (VS Code offers it when you open this folder).
4. **File > Open Folder** and choose `spring-mvc-zero-to-hero` (the folder that holds `pom.xml`).
5. Wait for the Java extension to finish importing the Maven project (first time needs internet).
6. In a terminal: `mvn clean compile`

## Running a step

**VS Code (recommended):** open *Run and Debug* (Ctrl+Shift+D), pick a step, press F5.

**Terminal:**

```bash
mvn compile exec:java -Dexec.mainClass=com.codingco.step01_di.VehicleApp
mvn compile exec:java -Dexec.mainClass=com.codingco.common.WebLauncher -Dexec.args=step04
```

Web steps serve http://localhost:8080/. Stop one (Ctrl+C or the red square) before starting the next.
For another port add the JVM option `-Dport=9090`.

After editing XML or Java, restart the step.

Next: [Step 1](01-ioc-di.md)
