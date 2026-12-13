# Actividad Semana 8

Implementación de la App `Llanquihue Tour vFinal`?.

## Integrantes

* Jorge Botarro Westerhout

## Estructura

* Model
    - `Registrable`: Interfaz usada para mostrar informacion
    - `ServicioTuristico`: Clase base, implementa `Registrable`
        - `ExcursionCultural`
        - `PaseoLacustre`
        - `RutaGastronomica`
    - `Vehiculo`: Clase base, implementa `Registrable`
        - `Bus`
        - `Automovil`
    - `Persona`: Clase base, implementa `Registrable`
        - `GuiaTuristico`
        - `CallCenter`
        - `Secretario`
* Data:
    - `GestorEntidades`: Interfaz usada para generar datos de prueba
    - `GestorServicios`: Implementa `GestorEntidades`
    - `GestorPersonas`: Implementa `GestorEntidades`
    - `GestorVehiculos`: Implementa `GestorEntidades`
* App
    - `Editor`: GUI para edición de los datos de prueba
    - `Main`: Punto de entrada de la App

## Instrucciones de uso

Este proyecto fue realizado en IntelliJ IDEA, pero puede ser ejecutado en cualquier IDE de Java.
Basta con abrir la carpeta base en el IDE y ejecutar la clase Main.java

## Video explicacativo

[https://www.youtube.com/watch?v=IzomI48rNkI](Youtube)
