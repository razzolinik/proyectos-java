# Proyectos-Java

Proyecto Java de laboratorio que contiene dos ejercicios propuestos en paquetes separados:

- Enunciado 1: gestión de pinturas
- Enunciado 2: gestión de temperaturas por latitud

## Descripción

Este proyecto está desarrollado en Java y organiza la lógica en paquetes para separar cada ejercicio del laboratorio. Incluye clases para lectura desde consola, manejo de datos y menús interactivos.

## Estructura del proyecto

- src/enunciado1/: clases del ejercicio de pinturas
  - Pintura.java
  - PinturasApp.java
  - EntradaSalida.java
  - Principal.java
- src/enunciado2/: clases del ejercicio de temperaturas
  - Temperaturas.java
  - AppTemperaturas.java
  - Principal.java
- build.xml: configuración de Ant del proyecto
- nbproject/: archivos de NetBeans

## Requisitos

- Java JDK 8 o superior
- Un entorno como NetBeans, VS Code con extensiones de Java o terminal de comandos

## Cómo ejecutar

### Opción 1: desde NetBeans
1. Abre el proyecto en NetBeans.
2. Ejecuta la clase principal correspondiente:
   - Para el ejercicio 2: src/enunciado2/Principal.java
   - Para el ejercicio 1, puedes habilitar el main en src/enunciado1/Principal.java si lo necesitas.

### Opción 2: desde terminal
Compila todos los archivos Java:

```bash
javac -d build/classes $(find src -name "*.java")
```

Ejecuta el ejercicio 2:

```bash
java -cp build/classes enunciado2.Principal
```

## Funcionalidades principales

### Ejercicio 1: Pinturas
- Cargar datos de pinturas
- Mostrar listado de pinturas
- Incrementar precios
- Eliminar una pintura según su código

### Ejercicio 2: Temperaturas
- Cargar latitudes y temperaturas
- Buscar el promedio según una latitud específica
- Calcular promedios por hemisferios

## Notas

El proyecto está pensado como práctica académica de programación orientada a objetos en Java y puede adaptarse o ampliarse según los requisitos del laboratorio.
