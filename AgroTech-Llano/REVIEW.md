# Revisión de Código por Pares

Revisor: Willy Stiven Saenz
Compañero*:uan Sebastian Ortiz
Tiempo: 10 minutos
Tipo: Análisis estático, sin ejecutar el código.

## 1. Fallo de diseño / Refactorización

Se identificó como oportunidad de mejora la distribución de responsabilidades entre las clases. Se recomienda que cada sensor maneje principalmente su comportamiento específico y que la estación se encargue de administrar y procesar la colección de sensores. Esto facilita el mantenimiento y aprovecha mejor el polimorfismo.

## 2. Encapsulamiento

El código utiliza clases y atributos que permiten aplicar el concepto de encapsulamiento. Como mejora, se recomienda mantener los atributos privados y controlar su modificación mediante métodos de acceso.

## 3. Herencia y polimorfismo

Se observa una estructura adecuada para utilizar una clase base "Sensor" y especializaciones para los diferentes tipos de sensores. Esto permite aplicar herencia y polimorfismo.

## 4. Convenciones CamelCase

Se verificó el uso de las convenciones de nombres de Java:

Clases: "SensorTemperatura", "SensorHumedadSuelo". Métodos: "tomarLectura()", "procesarLecturas()".
Variables: "humedadPct".

Evaluación: Cumple en términos generales con PascalCase para clases y camelCase para métodos y variables.

## Conclusión

El código presenta una estructura adecuada de POO. La principal oportunidad de mejora está en separar claramente las responsabilidades de cada clase y mantener un encapsulamiento estricto. La revisión se realizó únicamente mediante lectura estática, sin ejecutar el código.
