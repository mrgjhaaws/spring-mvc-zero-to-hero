# Troubleshooting

| Symptom | Fix |
|---|---|
| `Address already in use` | stop the other step, or add `-Dport=9090` |
| `Not found: .../webapps/stepNN` | run from the project root |
| 404 on `/` in steps 5-8 | check `index.jsp` and the `*.html` mapping |
| `${...}` or `<c:forEach>` shown as text | keep the taglib line and `version="3.1"` in `web.xml` |
| `BeanCreationException` | read the **last** "Caused by"; usually a wrong class name in XML |
| XML schema errors | namespace and `schemaLocation` must both be declared |
| `No qualifying bean` | package missing from `component-scan`, or bean not declared |
| Red errors in VS Code after opening | *Java: Clean Java Language Server Workspace* |
| Dependencies not downloading | check internet or proxy, then `mvn -U clean compile` |
