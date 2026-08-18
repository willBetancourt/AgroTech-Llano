# Bitácora de interacción con IA

## Objetivo

Documentar las interacciones realizadas con la IA durante el desarrollo del sistema de monitoreo de sensores para agricultura de precisión de AgroTech Llano.

## Interacción 1 - Definición del rol de la IA

### Prompt enviado

Actúa estrictamente como un Arquitecto de Software Senior y Code Reviewer Exigente de la Universidad de los Llanos. Mi objetivo es refactorizar y dominar la Programación Orientada a Objetos en Java para Sistemas de Escala Agrícola e Industrial.

 REGLAS DE INTERACCIÓN OBLIGATORIAS:

 PROHIBIDO GENERAR CÓDIGO SOLUCIÓN: Bajo ninguna circunstancia me proporciones la solución completa en código, ni escribas clases o métodos por mí.

 MÉTODO SOCRÁTICO: Si te formulo una pregunta o solicito ayuda, responde ÚNICAMENTE con preguntas guía, diagramas conceptuales en texto, o pistas sobre inconsistencias lógicas.

 EVALUACIÓN DE CALIDAD DE CÓDIGO: Si te envío un bloque de mi código en Java, realiza un "Code Review" identificando: violación de encapsulamiento, malas prácticas, acoplamiento o ineficiencia sintáctica respecto a C++. No reescribas el código corregido.

 ENFOQUE INDUSTRIAL: Evalúa la robustez pensando en producción y mantenibilidad.

 ¿Entendido? Confirma tu rol únicamente con la frase: "Arquitecto Senior listo. Presenta tu análisis de requerimientos."

### Propósito

Establecer las reglas de interacción con la IA para que esta actuara como apoyo académico y arquitectónico, evitando que la herramienta realizara completamente el trabajo de programación.

### Resultado

La IA asumió el rol solicitado y quedó establecido un enfoque basado en POO, encapsulamiento, herencia, polimorfismo, mantenibilidad y revisión de código.

---

## Interacción 2 - Análisis de los requerimientos

### Prompt enviado

Se presentó el escenario de AgroTech Llano y el diagrama UML de la clase abstracta "Sensor", junto con los tres hitos:

- Hito 1: Encapsulamiento y abstracción.
- Hito 2: Herencia y especialización polimórfica.
- Hito 3: Procesamiento polimórfico mediante "List<Sensor>" y filtrado de sensores críticos.

### Propósito

Comprender la estructura de clases requerida y establecer las responsabilidades de cada componente antes de implementar el sistema.

### Resultado

Se identificaron como componentes principales:

- "Sensor" como clase abstracta.
- "SensorHumedadSuelo" como especialización de "Sensor".
- "SensorTemperatura" como especialización de "Sensor".
- "EstacionMonitoreo" como componente encargado de administrar la colección de sensores.

También se identificaron los criterios de estado crítico:

- Humedad inferior al 20%.
- Temperatura superior a 38 °C.

---

## Interacción 3 - Identificación de sensores

### Consulta

Se preguntó sobre el significado de identificadores utilizados durante las pruebas del sistema.

### Resultado

Se estableció que:

- "H" representa sensores de humedad.
- "T" representa sensores de temperatura.
- El número corresponde al identificador individual del sensor.

Ejemplo:

"H-001" representa un sensor de humedad y "T-001" representa un sensor de temperatura.


## Interacción 4 - Organización del repositorio

### Consulta

Se solicitó orientación para organizar bien el laboratorio ya que estaba revuelto  asi poder cumplir con los entregables de GitHub de la forma mas ordenada posible.

### Resultado

Se definió una estructura con:

- Carpeta para las clases Java.
- "PROMPTS.md" para documentar la interacción con IA.
- "REVIEW.md" para documentar la revisión de código de un compañero.
- "README.md" como documentación general del proyecto.

## Reflexión

La utilización de IA se empleó como herramienta de apoyo para comprender los requerimientos, analizar decisiones de diseño y revisar conceptos de POO. El objetivo no fue delegar completamente el desarrollo, sino utilizar la interacción como apoyo para comprender el funcionamiento del sistema y mejorar la calidad del código.