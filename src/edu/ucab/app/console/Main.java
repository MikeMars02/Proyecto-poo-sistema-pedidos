package edu.ucab.app.console;

import edu.ucab.app.repository.*;
import edu.ucab.app.service.*;

public class Main {

    public static void main(String[] args) {
        ClienteRepository clienteRepo = new ClienteRepository();
        ProductoRepository productoRepo = new ProductoRepository();
        PedidoRepository pedidoRepo = new PedidoRepository();

        ClienteService clienteService = new ClienteService(clienteRepo);
        ProductoService productoService = new ProductoService(productoRepo);
        PedidoService pedidoService = new PedidoService(pedidoRepo, clienteService, productoService);

        cargarDatosDemo(clienteService, productoService, pedidoService);

        MenuConsole menu = new MenuConsole(clienteService, productoService, pedidoService);
        menu.iniciar();
    }

    private static void cargarDatosDemo(ClienteService clienteService, ProductoService productoService, PedidoService pedidoService) {
        try {
            clienteService.registrarCliente("CLI-001", "María Rodríguez", "maria.rodriguez@email.com");
            clienteService.registrarCliente("CLI-002", "Carlos Gómez", "carlos.gomez@email.com");

            productoService.registrarProducto("PROD-101", "Laptop HP 15\"", 750.00);
            productoService.registrarProducto("PROD-102", "Mouse Inalámbrico Logitech", 25.00);
            productoService.registrarProducto("PROD-103", "Teclado Mecánico RGB", 60.00);

            pedidoService.crearPedido("PED-001", "CLI-001");
            pedidoService.agregarProductoAPedido("PED-001", "PROD-101", 1);
            pedidoService.agregarProductoAPedido("PED-001", "PROD-102", 2);
        } catch (Exception e) {
            System.err.println("Error al cargar datos demo: " + e.getMessage());
        }
    }
}
```[cite: 14, 15, 16]
