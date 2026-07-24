Proyecto Demostrativo, muestra la estructura base de la creación de scripts siguiendo un patró de diseño y el output (EvidenceReports) personalizado, 
este proyecto es alimentado por mi framework personal (SingularFW) el cual
provee las utilerias y clases necesarias para la orquestación de la construcción de scripts automatizados en las diferentes plataformas (Web, Mobile y Desktop)

Tecnologías aplicadas en mi framework SingularFW:

- Lenguaje principal: Java

Maven
TestNG
Junit

- Drivers
Selenium
Appium (UIAutomator2, NovaWindows, images plugin)
wrapper UIAutomation.dll nativa de windows
AutoIt
Sikulix

- Algunas Utilerías destacadas
SQLUtil para facil acceso y conexiones a BD mediante jdbc (Orale, Sql, PostgresSQL, MongoDB, etc).
PasswordUtil para facil encripción de contraseñas y datos sensibles y no exponerlos en los scripts por seguridad
AdbUtil para ejecutar comandos abd en automatización mobile usando appium

- Data Provider
Clase para consumir el data provider particular en cada script y parametrizar valores especificos en cada test.

- Reporteo
Generación de PDF de evidencias al finalizar cada test, clase lista para agregar pasos, screenshots, texto y tablas de resultado de BD directamente en los scripts automatizados.
Banner y colores personalizables según el negocio o empresa.

- Integración CI/CD
Jenkins
Azure Pipelines
Github Actions

Este framework es personalizable y adaptativo a las necesidades que el cliente y/o proyectos requiera.
