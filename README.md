# Sistema de Gestión de Transporte Público

Sistema de consola desarrollado en Java para la administración de operaciones de transporte. Permite gestionar buses, choferes, rutas, pasajeros y venta de boletos aplicando principios de Programación Orientada a Objetos.

## Características Principales

* **Gestión de Usuarios y Flota:** Registro de choferes, pasajeros (frecuentes y eventuales) y buses con control de capacidad.
* **Gestión de Rutas:** Creación de rutas con origen, destino, precio base y paradas intermedias. Asignación de buses y choferes a rutas específicas.
* **Venta de Boletos:** Emisión de boletos con validación de asientos disponibles en el bus y aplicación de descuentos según el tipo de pasajero.
* **Reportes:** * Ingresos totales por día o acumulados.
  * Ranking de rutas más utilizadas.
  * Buses y choferes disponibles (no asignados).
  * Historial de boletos vendidos por ruta.
* **Catálogo:** Visualización detallada de todos los registros del sistema.
* **Datos de Prueba:** Comando de inicialización rápida (opción 99) para poblar el sistema y facilitar pruebas.

## Tecnologías Utilizadas

* **Lenguaje:** Java.
* **Conceptos Implementados:** Programación Orientada a Objetos (Clases, Interfaces, Herencia), Clases Wrapper y modularidad por paquetes.
* **Estructuras de Datos:** Colecciones (`List`, `ArrayList`).
* **Manejo de Errores:** Excepciones personalizadas para validación de reglas de negocio.

## Uso

1. Clonar el repositorio en el entorno local.
2. Compilar el proyecto garantizando la correcta resolución de los paquetes (`M0_Base`, `M1_Gestion_Rutas`, `M2_Gestion_Buses`, etc.).
3. Ejecutar la clase principal (`Main.java`).
4. Navegar por las opciones ingresando los números correspondientes en la consola.
