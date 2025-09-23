El proyecto consiste en una aplicación Java desarrollada con Maven, que implementa operaciones básicas (como suma y resta) y pruebas automatizadas.
Se ha configurado un flujo de Integración Continua (CI) mediante pipelines en GitHub Actions, GitLab CI y Jenkins, con las siguientes características:
•	Maven + Java 17 como base de desarrollo.
•	JUnit 5 para pruebas unitarias.
•	Selenium WebDriver para pruebas de integración en navegador (ejecutado en modo headless).
•	JaCoCo para generar reportes de cobertura de código.
•	Reportes HTML de pruebas y cobertura generados con mvn site.
Este entorno asegura que cada cambio en el repositorio pase por un proceso automático de compilación, pruebas y generación de métricas de calidad.
------------000---------------
La estrategia se diseñó para garantizar calidad en diferentes niveles:
1.	Pruebas unitarias
Validan métodos individuales (ej. suma, resta).
Ejecutadas con JUnit 5 y gestionadas por Surefire.
2.	Pruebas de integración
Verifican la interacción con componentes externos (ej. Selenium validando que (http://localhost:63342/evaluacion_3/target/site/jacoco/org.example/index.html) se abre y muestra un título correcto).
Ejecutadas con JUnit 5 y gestionadas por Failsafe.
3.	Cobertura de código (JaCoCo)
Mide el porcentaje de líneas y métodos cubiertos por las pruebas.
Reporte accesible en target/site/jacoco/index.html.
4.	Reportes automáticos
Generados en HTML (target/site/) para facilitar análisis visual.
Publicados como artefactos en CI/CD (GitHub Actions, GitLab, Jenkins).
5.	Integración Continua (CI)
Cada push activa el pipeline.
Stages: Build → Unit Tests → Integration Tests → Reports (HTML + JaCoCo).
Los fallos en pruebas o cobertura rompen la build, evitando que código defectuoso llegue a producción.


