# Sistema de Reservas de Transporte - Examen Primer Parcial
**Universidad del Pedregal - Ingeniería en Sistemas Computacionales (4to Semestre)**
**Profesor: Luis Alberto Ochoa García**
**Alumno: Mario García Bonal**

## Descripción del Proyecto
Este sistema es una implementación en Java puro para gestionar reservas de transporte. Cumple con los requerimientos de cálculo de costos dinámicos, aplicación de promociones y registro de eventos, aplicando principios de Programación Orientada a Objetos. El proyecto está configurado con Maven para facilitar su compilación y ejecución.

### Patrones de Diseño Implementados:
1. **Factory Method:** Se utilizó para la creación de los transportes. Esto permite agregar nuevos tipos de transporte en el futuro sin modificar el código existente.
2. **Singleton:** Se aplicó en la clase `RegistroEventos` para garantizar que exista un único punto de registro en todo el sistema.
3. **Polimorfismo:** Se usó mediante la interfaz `Promocion` para poder intercambiar los tipos de descuento dinámicamente en tiempo de ejecución.

## Instrucciones de Ejecución

1. Abre el proyecto como un "Proyecto Maven".
2. Localiza la clase principal en `src/main/java/Main.java`.
3. Ejecuta el archivo. En la consola se mostrará el flujo de dos reservas de prueba y un cambio dinámico de promoción.

## Extensibilidad del Sistema

El diseño del sistema permite agregar nuevas funcionalidades sin modificar las clases que ya existen.

### ¿Cómo agregar un nuevo tipo de transporte?
1. Ir al paquete `modelo` y crear una nueva clase (por ejemplo, `Moto.java`) que implemente la interfaz `Transporte`. Ahí se define su propia lógica matemática para calcular el costo.
2. Ir al paquete `logica` y crear su respectiva clase creadora (por ejemplo, `FabricaMoto.java`) que implemente la interfaz `TransporteFactory`.
3. Listo. El nuevo transporte ya puede ser instanciado desde el `main` usando su propia fábrica, sin tocar el código de las demás fábricas o transportes.

### ¿Cómo agregar una nueva promoción?
1. Ir al paquete `logica` y crear una nueva clase (por ejemplo, `DescuentoEstudiante.java`) que implemente la interfaz `Promocion`.
2. Escribir la regla matemática dentro del método `aplicarDescuento`.
3. La nueva promoción podrá ser inyectada en cualquier objeto `Reserva` sin necesidad de modificar la clase `Reserva`.

