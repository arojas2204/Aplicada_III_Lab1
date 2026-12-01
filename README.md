<img width="538" height="376" alt="image" src="https://github.com/user-attachments/assets/8bdf8761-6fb6-4ba2-8041-d3204ea2eb91" /># AppAreas - Calculadora de Áreas Geométricas

## Información académica

- Universidad: Universidad Nacional de Cajamarca
- Carrera: Ingeniería de Sistemas
- Curso: Programación Aplicada III
- Práctica: Semana 03
- Tema: Planificación y Desarrollo Ágil de AppAreas
- Año: 2026

## Integrantes

- Infante Narro, Jesús Alonso
- Rojas Arévalo, Alejandra Nicole

## Descripción del proyecto

AppAreas es una aplicación móvil desarrollada en Android Studio que permite calcular el área de cuatro figuras geométricas mediante una interfaz sencilla, intuitiva y personalizada.

El proyecto aplica los principios de Programación Orientada a Objetos (POO), planificación ágil y control de versiones mediante Git y GitHub.

## Objetivo

Desarrollar una aplicación móvil Android que permita calcular áreas geométricas, aplicando conceptos de programación orientada a objetos y trabajo colaborativo.

## Funcionalidades

- Menú principal con cuatro figuras geométricas.
- Cálculo del área de un triángulo.
- Cálculo del área de un cuadrado.
- Cálculo del área de un rectángulo.
- Cálculo del área de un círculo.
- Ingreso de valores enteros y decimales.
- Validación de campos vacíos.
- Validación de dimensiones negativas o iguales a cero.
- Presentación de resultados con dos decimales.
- Limpieza de campos.
- Navegación entre pantallas.
- Personalización de colores según la figura seleccionada.

## Fórmulas implementadas

|    Figura   |      Fórmula        | Datos requeridos |
|-------------|---------------------|------------------|
| Triángulo   | (base × altura) / 2 | Base y altura    |
| Cuadrado    | lado²               | Lado             |
| Rectángulo  | base × altura       | Base y altura    |
| Círculo     | π × radio²          | Radio            |

## Tecnologías utilizadas

- Android Studio
- Java
- XML
- Android SDK
- Gradle
- Git
- GitHub

## Programación Orientada a Objetos

El proyecto implementa los cuatro pilares de la POO:

- Abstracción: mediante la clase abstracta FiguraGeometrica.
- Encapsulamiento: mediante los atributos de las clases.
- Herencia: mediante las clases que extienden FiguraGeometrica.
- Polimorfismo: mediante la implementación del método calcularArea() en cada figura geométrica.

## Estructura del proyecto

    app/
    └── src/
        └── main/
            ├── java/
            │   ├── model/
            │   │   ├── FiguraGeometrica.java
            │   │   ├── Triangulo.java
            │   │   ├── Cuadrado.java
            │   │   ├── Rectangulo.java
            │   │   └── Circulo.java
            │   └── pe.unc.paiii.example.appareas/
            │       ├── MainActivity.java
            │       └── CalculoActivity.java
            ├── res/
            │   ├── layout/
            │   │   ├── activity_main.xml
            │   │   └── activity_calculo.xml
            │   └── values/
            └── AndroidManifest.xml

## Metodología de desarrollo

El desarrollo del proyecto se organiza mediante planificación ágil, considerando:

- Historias de usuario.
- Criterios de aceptación.
- Sprint Backlog.
- Priorización de tareas.
- Distribución de responsabilidades.
- Pruebas de funcionamiento.

## Trabajo colaborativo

Para el desarrollo se utilizaron ramas independientes:

| Rama               | Responsabilidad                  |
|--------------------|----------------------------------|
| main               | Rama principal del proyecto      |
| feature/interfaz   | Diseño, navegación e interacción |
| feature/logica-poo | Clases y lógica matemática       |

La integración del código se realiza mediante Pull Requests, commits descriptivos y resolución de conflictos.

## Casos de prueba

| Caso              | Datos de entrada    | Resultado esperado |
|-------------------|---------------------|----------|
| Triángulo         | Base: 10, Altura: 6 | 30.00 u² |
| Cuadrado          | Lado: 5             | 25.00 u² |
| Rectángulo        | Base: 8, Altura: 4  | 32.00 u² |
| Círculo           | Radio: 3            | 28.27 u² |
| Valores decimales | Lado: 2.5           | 6.25 u² |
| Campos vacíos     | Sin datos           | Mensaje de error |
| Valor negativo    | -5                  | Mensaje de error |
| Valor cero        | 0                   | Mensaje de error |

## Instalación y ejecución

1. Clonar el repositorio:

       git clone https://github.com/arojas2204/Aplicada_III_Lab1.git

2. Abrir el proyecto en Android Studio.
3. Sincronizar las dependencias de Gradle.
4. Seleccionar un emulador o dispositivo Android compatible.
5. Presionar el botón Run.
6. Seleccionar una figura geométrica e ingresar sus dimensiones.


## Capturas de pantalla

### Menú principal

<img src="screenshots/menu.png" width="250">

### Cálculo de áreas

| Triángulo | Cuadrado |
|---|---|
| <img src="screenshots/triangulo.png" width="250"> | <img src="screenshots/cuadrado.png" width="250"> |

| Rectángulo | Círculo |
|---|---|
| <img src="screenshots/rectangulo.png" width="250"> | <img src="screenshots/circulo.png" width="250"> |

### Validación de datos

<img src="screenshots/validacion.png" width="250">


## Conclusión

AppAreas permite aplicar los conocimientos de programación orientada a objetos en el desarrollo de aplicaciones móviles, fortaleciendo las habilidades de diseño de interfaces, validación de datos, planificación ágil y trabajo colaborativo mediante herramientas de control de versiones.

---

Proyecto académico - Universidad Nacional de Cajamarca - 2026.
