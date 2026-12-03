# Sistema de Gestión de Pedidos y Entregas

Aplicación de consola desarrollada en Java aplicando los principios de la Programación Orientada a Objetos (POO) para gestionar clientes, productos, pedidos y el seguimiento de entregas.

## Integrantes del equipo

* **Maikell Eduardo Fernández López:** Diseño e implementación del modelo de dominio (`model`).
* **[Nombre Integrante 2]:** Definición y manejo de excepciones personalizadas (`exception`).
* **[Nombre Integrante 3]:** Implementación del almacenamiento temporal en memoria (`repository`) y las reglas de negocio (`service`).
* **[Nombre Integrante 4]:** Desarrollo de la interfaz de usuario por consola y punto de entrada (`console`).

## Estructura del proyecto

```text
src/
└── edu/
    └── ucab/
        └── app/
            ├── console/      # Interacción con el usuario y clase Main
            ├── exception/    # Excepciones propias de la aplicación
            ├── model/        # Clases del dominio (Cliente, Producto, Pedido, etc.)
            ├── repository/   # Almacenamiento temporal en memoria
            └── service/      # Coordinación de operaciones y reglas de negocio
