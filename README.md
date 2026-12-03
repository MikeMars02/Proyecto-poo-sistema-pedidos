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
```

## Requisitos previos

* **Java Development Kit (JDK):** Versión 17 o superior instalado y configurado en el `PATH` del sistema.

## Instrucciones de compilación y ejecución

1. **Clonar el repositorio y entrar a la carpeta raíz del proyecto:**
   ```bash
   git clone [https://github.com/MikeMars02/Proyecto-poo-sistema-pedidos.git](https://github.com/MikeMars02/Proyecto-poo-sistema-pedidos.git)
   cd Proyecto-poo-sistema-pedidos
   ```

2. **Compilar el código fuente:**
   Desde la raíz del proyecto, ejecuta el siguiente comando para compilar las clases dentro de la carpeta `bin/` (excluida en el `.gitignore`):
   ```bash
   javac -d bin -sourcepath src src/edu/ucab/app/console/Main.java
   ```

3. **Ejecutar la aplicación de consola:**
   ```bash
   java -cp bin edu.ucab.app.console.Main
   ```
