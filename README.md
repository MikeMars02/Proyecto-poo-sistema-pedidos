# Sistema de Gestión de Pedidos y Entregas

Aplicación de consola desarrollada en Java aplicando los principios de la Programación Orientada a Objetos (POO) para gestionar clientes, productos, pedidos y el seguimiento de entregas.

## Integrantes del equipo

* **Maikell Eduardo Fernández López:** Diseño e implementación del modelo de dominio (`model`).
* **Francisco Alejandro Velásquez Gamboa:** Definición y manejo de excepciones personalizadas (`exception`).
* **Samantha Elena Hidalgo Flores:** Implementación del almacenamiento temporal en memoria (`repository`) y las reglas de negocio (`service`).
* **Gabriel Jesus Khajikian Rodriguez:** Desarrollo de la interfaz de usuario por consola y punto de entrada (`console`).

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
 ## Diagrama de clase
classDiagram
    direction TB

    class EstadoPedido {
        <<enumeration>>
        CREADO
        CONFIRMADO
        PROCESADO
        CANCELADO
    }

    class ModalidadEntrega {
        <<interface>>
        +getNombre() String
        +calcularCostoEntrega(double subtotalPedido) double
    }

    class RetiroEstablecimiento {
        +getNombre() String
        +calcularCostoEntrega(double subtotalPedido) double
    }

    class EntregaEstandar {
        -double COSTO_FIJO$
        +getNombre() String
        +calcularCostoEntrega(double subtotalPedido) double
    }

    class EntregaExpress {
        -double COSTO_FIJO$
        -double PORCENTAJE_RECARGO$
        +getNombre() String
        +calcularCostoEntrega(double subtotalPedido) double
    }

    class Cliente {
        -String id
        -String nombre
        -String email
        +getId() String
        +getNombre() String
        +setNombre(String nombre) void
        +getEmail() String
        +setEmail(String email) void
    }

    class Producto {
        -String id
        -String descripcion
        -double precio
        +getId() String
        +getDescripcion() String
        +setDescripcion(String descripcion) void
        +getPrecio() double
        +setPrecio(double precio) void
    }

    class ItemPedido {
        -Producto producto
        -int cantidad
        +getProducto() Producto
        +getCantidad() int
        +setCantidad(int cantidad) void
        +getSubtotalItem() double
    }

    class Pedido {
        -String id
        -Cliente cliente
        -List~ItemPedido~ items
        -EstadoPedido estado
        -ModalidadEntrega modalidadEntrega
        +getId() String
        +getCliente() Cliente
        +getEstado() EstadoPedido
        +getModalidadEntrega() ModalidadEntrega
        +setModalidadEntrega(ModalidadEntrega modalidadEntrega) void
        +getItems() List~ItemPedido~
        +agregarProducto(Producto producto, int cantidad) void
        +eliminarProducto(String idProducto) void
        +calcularSubtotal() double
        +calcularCostoEnvio() double
        +calcularTotal() double
        +confirmar() void
        +procesar() void
        +cancelar() void
    }

    class Repository~T, ID~ {
        <<interface>>
        +guardar(T entidad) void
        +buscarPorId(ID id) Optional~T~
        +listarTodos() List~T~
        +existe(ID id) boolean
        +eliminar(ID id) void
    }

    class ClienteRepository {
        -Map~String, Cliente~ mapaClientes
        +guardar(Cliente cliente) void
        +buscarPorId(String id) Optional~Cliente~
        +listarTodos() List~Cliente~
        +existe(String id) boolean
        +eliminar(String id) void
    }

    class ProductoRepository {
        -Map~String, Producto~ mapaProductos
        +guardar(Producto producto) void
        +buscarPorId(String id) Optional~Producto~
        +listarTodos() List~Producto~
        +existe(String id) boolean
        +eliminar(String id) void
    }

    class PedidoRepository {
        -Map~String, Pedido~ mapaPedidos
        +guardar(Pedido pedido) void
        +buscarPorId(String id) Optional~Pedido~
        +listarTodos() List~Pedido~
        +existe(String id) boolean
        +eliminar(String id) void
        +buscarPorCliente(String idCliente) List~Pedido~
        +buscarPorEstado(EstadoPedido estado) List~Pedido~
    }

    class ClienteService {
        -ClienteRepository clienteRepository
        +registrarCliente(String id, String nombre, String email) void
        +obtenerClientePorId(String id) Cliente
        +listarClientes() List~Cliente~
    }

    class ProductoService {
        -ProductoRepository productoRepository
        +registrarProducto(String id, String descripcion, double precio) void
        +obtenerProductoPorId(String id) Producto
        +listarProductos() List~Producto~
    }

    class PedidoService {
        -PedidoRepository pedidoRepository
        -ClienteService clienteService
        -ProductoService productoService
        +crearPedido(String idPedido, String idCliente) Pedido
        +agregarProductoAPedido(String idPedido, String idProducto, int cantidad) void
        +eliminarProductoDePedido(String idPedido, String idProducto) void
        +cambiarModalidadEntrega(String idPedido, ModalidadEntrega modalidad) void
        +confirmarPedido(String idPedido) void
        +procesarPedido(String idPedido) void
        +cancelarPedido(String idPedido) void
        +obtenerPedidoPorId(String idPedido) Pedido
        +listarTodosLosPedidos() List~Pedido~
        +listarPedidosPorCliente(String idCliente) List~Pedido~
        +listarPedidosPorEstado(EstadoPedido estado) List~Pedido~
    }

    class MenuConsole {
        -ClienteService clienteService
        -ProductoService productoService
        -PedidoService pedidoService
        -Scanner scanner
        +iniciar() void
    }

    class Main {
        +main(String[] args)$ void
    }

    class ProyectoException {
        <<Exception>>
    }

    class DatoInvalidoException
    class EntidadDuplicadaException
    class EntidadNoEncontradaException
    class OperacionNoPermitidaException

    ModalidadEntrega <|.. RetiroEstablecimiento
    ModalidadEntrega <|.. EntregaEstandar
    ModalidadEntrega <|.. EntregaExpress

    Pedido "1" --> "1" Cliente
    Pedido "1" *-- "0..*" ItemPedido
    ItemPedido "0..*" --> "1" Producto
    Pedido "1" --> "1" ModalidadEntrega
    Pedido --> EstadoPedido

    Repository <|.. ClienteRepository
    Repository <|.. ProductoRepository
    Repository <|.. PedidoRepository

    ClienteRepository "1" o-- "0..*" Cliente
    ProductoRepository "1" o-- "0..*" Producto
    PedidoRepository "1" o-- "0..*" Pedido

    ClienteService --> ClienteRepository
    ProductoService --> ProductoRepository
    PedidoService --> PedidoRepository
    PedidoService --> ClienteService
    PedidoService --> ProductoService
    PedidoService --> Pedido

    MenuConsole --> ClienteService
    MenuConsole --> ProductoService
    MenuConsole --> PedidoService
    Main ..> MenuConsole
    Main ..> ClienteService
    Main ..> ProductoService
    Main ..> PedidoService

    ProyectoException <|-- DatoInvalidoException
    ProyectoException <|-- EntidadDuplicadaException
    ProyectoException <|-- EntidadNoEncontradaException
    ProyectoException <|-- OperacionNoPermitidaException

    ClienteService ..> EntidadDuplicadaException
    ClienteService ..> EntidadNoEncontradaException
    ProductoService ..> EntidadDuplicadaException
    ProductoService ..> EntidadNoEncontradaException
    PedidoService ..> EntidadDuplicadaException
    PedidoService ..> EntidadNoEncontradaException
    PedidoService ..> OperacionNoPermitidaException
    PedidoService ..> DatoInvalidoException
    Pedido ..> DatoInvalidoException
    Pedido ..> OperacionNoPermitidaException
    MenuConsole ..> ProyectoException

 
## Requisitos previos

* **Java Development Kit (JDK):** Versión 17 o superior instalado y configurado en el `PATH` del sistema.

## Instrucciones de compilación y ejecución

1. **Clonar el repositorio y entrar a la carpeta raíz del proyecto:**
   ```bash
   git clone https://github.com/MikeMars02/Proyecto-poo-sistema-pedidos.git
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
