package edu.ucab.app.console;

import edu.ucab.app.exception.ProyectoException;
import edu.ucab.app.model.*;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

import java.util.List;
import java.util.Scanner;

public class MenuConsole {
    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final PedidoService pedidoService;
    private final Scanner scanner;

    public MenuConsole(ClienteService clienteService, ProductoService productoService, PedidoService pedidoService) {
        this.clienteService = clienteService;
        this.productoService = productoService;
        this.pedidoService = pedidoService;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1":
                    gestionClientes();
                    break;
                case "2":
                    gestionProductos();
                    break;
                case "3":
                    gestionPedidos();
                    break;
                case "4":
                    consultas();
                    break;
                case "5":
                    salir = true;
                    System.out.println("\n¡Gracias por usar el Sistema de Gestión de Pedidos!");
                    pausar(500);
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    pausar(600);
            }
        }
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n==========================================");
        System.out.println("  SISTEMA DE GESTIÓN DE PEDIDOS Y ENTREGAS");
        System.out.println("==========================================");
        System.out.println("1. Gestión de Clientes");
        System.out.println("2. Gestión de Productos");
        System.out.println("3. Gestión de Pedidos");
        System.out.println("4. Consultas y Reportes");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void gestionClientes() {
        System.out.println("\n--- GESTIÓN DE CLIENTES ---");
        System.out.println("1. Registrar Cliente");
        System.out.println("2. Listar Clientes");
        System.out.print("Opción: ");
        String op = scanner.nextLine().trim();
        try {
            if ("1".equals(op)) {
                System.out.print("ID del cliente: ");
                String id = scanner.nextLine();
                System.out.print("Nombre completo: ");
                String nombre = scanner.nextLine();
                System.out.print("Correo electrónico: ");
                String email = scanner.nextLine();
                System.out.print("Procesando registro...");
                pausar(400);
                clienteService.registrarCliente(id, nombre, email);
                System.out.println("\n--> Cliente registrado exitosamente.");
                pausarParaContinuar();
            } else if ("2".equals(op)) {
                List<Cliente> clientes = clienteService.listarClientes();
                if (clientes.isEmpty()) {
                    System.out.println("No hay clientes registrados.");
                } else {
                    clientes.forEach(System.out::println);
                }
                pausarParaContinuar();
            } else {
                System.out.println("Opción inválida. Volviendo al menú principal.");
                pausar(600);
            }



        } catch (ProyectoException | IllegalArgumentException e) {
            System.err.println("ERROR: " + e.getMessage());
            pausar(800);
        }
    }

    private void gestionProductos() {
        System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
        System.out.println("1. Registrar Producto");
        System.out.println("2. Listar Productos");
        System.out.print("Opción: ");
        String op = scanner.nextLine().trim();
        try {
            if ("1".equals(op)) {
                System.out.print("ID del producto: ");
                String id = scanner.nextLine();
                System.out.print("Descripción: ");
                String desc = scanner.nextLine();
                System.out.print("Precio: ");
                double precio = Double.parseDouble(scanner.nextLine());
                System.out.print("Registrando producto...");
                pausar(400);
                productoService.registrarProducto(id, desc, precio);
                System.out.println("\n--> Producto registrado exitosamente.");
                pausarParaContinuar();
            } else if ("2".equals(op)) {
                List<Producto> productos = productoService.listarProductos();
                if (productos.isEmpty()) {
                    System.out.println("No hay productos registrados.");
                } else {
                    productos.forEach(System.out::println);
                }
                pausarParaContinuar();
            } else {
                System.out.println("Opción inválida. Volviendo al menú principal.");
                pausar(600);
            }

        } catch (NumberFormatException e) {
            System.err.println("ERROR: El precio debe ser un valor numérico válido.");
            pausar(800);
        } catch (ProyectoException | IllegalArgumentException e) {
            System.err.println("ERROR: " + e.getMessage());
            pausar(800);
        }
    }

    private void gestionPedidos() {
        System.out.println("\n--- GESTIÓN DE PEDIDOS ---");
        System.out.println("1. Crear Pedido");
        System.out.println("2. Agregar Producto a Pedido");
        System.out.println("3. Eliminar Producto de Pedido");
        System.out.println("4. Cambiar Modalidad de Entrega");
        System.out.println("5. Confirmar Pedido");
        System.out.println("6. Procesar Pedido");
        System.out.println("7. Cancelar Pedido");
        System.out.print("Opción: ");
        String op = scanner.nextLine().trim();
        try {
            switch (op) {
                case "1":
                    System.out.print("ID del nuevo pedido: ");
                    String idP = scanner.nextLine();
                    System.out.print("ID del cliente existente: ");
                    String idC = scanner.nextLine();
                    pedidoService.crearPedido(idP, idC);
                    System.out.println("--> Pedido creado exitosamente en estado CREADO.");
                    pausarParaContinuar();
                    break;
                case "2":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    System.out.print("ID del producto: ");
                    String idProd = scanner.nextLine();
                    System.out.print("Cantidad: ");
                    int cant = Integer.parseInt(scanner.nextLine());
                    pedidoService.agregarProductoAPedido(idP, idProd, cant);
                    System.out.println("--> Producto agregado al pedido.");
                    pausarParaContinuar();
                    break;
                case "3":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    System.out.print("ID del producto a retirar: ");
                    idProd = scanner.nextLine();
                    pedidoService.eliminarProductoDePedido(idP, idProd);
                    System.out.println("--> Producto eliminado del pedido.");
                    pausarParaContinuar();
                    break;
                case "4":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    System.out.println("Seleccione modalidad: 1. Retiro ($0) | 2. Estándar ($5) | 3. Express ($10 + 5%)");
                    String mod = scanner.nextLine().trim();
                    ModalidadEntrega me;
                    switch (mod) {
                        case "1":
                            me = new RetiroEstablecimiento();
                            break;
                        case "2":
                            me = new EntregaEstandar();
                            break;
                        case "3":
                            me = new EntregaExpress();
                            break;
                        default:
                            System.out.println("Modalidad inválida. No se realizaron cambios.");
                            pausar(600);
                            return;
                    }
                    pedidoService.cambiarModalidadEntrega(idP, me);
                    System.out.println("--> Modalidad de entrega actualizada.");
                    pausarParaContinuar();
                    break;
                case "5":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    pedidoService.confirmarPedido(idP);
                    System.out.println("--> Pedido CONFIRMADO con éxito.");
                    pausarParaContinuar();
                    break;
                case "6":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    System.out.print("Procesando pedido...");
                    pausar(500);
                    pedidoService.procesarPedido(idP);
                    System.out.println("\n--> Pedido PROCESADO con éxito.");
                    pausarParaContinuar();
                    break;
                case "7":
                    System.out.print("ID del pedido: ");
                    idP = scanner.nextLine();
                    pedidoService.cancelarPedido(idP);
                    System.out.println("--> Pedido CANCELADO.");
                    pausarParaContinuar();
                    break;
                default:
                    System.out.println("Opción inválida. Volviendo al menú principal.");
                    pausar(600);
                    break;
            }
        } catch (NumberFormatException e) {
            System.err.println("ERROR: Ingrese un valor numérico entero válido.");
            pausar(800);
        } catch (ProyectoException | IllegalArgumentException e) {
            System.err.println("ERROR: " + e.getMessage());
            pausar(800);
        }
    }

    private void consultas() {
        System.out.println("\n--- CONSULTAS Y REPORTES (FR-12) ---");
        System.out.println("1. Buscar Pedido por ID");
        System.out.println("2. Listar Todos los Pedidos");
        System.out.println("3. Listar Pedidos por Cliente");
        System.out.println("4. Listar Pedidos por Estado");
        System.out.print("Opción: ");
        String op = scanner.nextLine().trim();
        try {
            switch (op) {
                case "1":
                    System.out.print("ID del pedido: ");
                    String id = scanner.nextLine();
                    Pedido p = pedidoService.obtenerPedidoPorId(id);
                    System.out.println(p);
                    pausarParaContinuar();
                    break;
                case "2":
                    List<Pedido> todos = pedidoService.listarTodosLosPedidos();
                    if (todos.isEmpty()) System.out.println("No hay pedidos registrados.");
                    else todos.forEach(System.out::println);
                    pausarParaContinuar();
                    break;
                case "3":
                    System.out.print("ID del cliente: ");
                    String idC = scanner.nextLine();
                    List<Pedido> porCliente = pedidoService.listarPedidosPorCliente(idC);
                    if (porCliente.isEmpty()) System.out.println("El cliente no posee pedidos.");
                    else porCliente.forEach(System.out::println);
                    pausarParaContinuar();
                    break;
                case "4":
                    System.out.println("Seleccione estado: 1. CREADO | 2. CONFIRMADO | 3. PROCESADO | 4. CANCELADO");
                    String st = scanner.nextLine().trim();
                    EstadoPedido ep;
                    switch (st) {
                        case "1":
                            ep = EstadoPedido.CREADO;
                            break;
                        case "2":
                            ep = EstadoPedido.CONFIRMADO;
                            break;
                        case "3":
                            ep = EstadoPedido.PROCESADO;
                            break;
                        case "4":
                            ep = EstadoPedido.CANCELADO;
                            break;
                        default:
                            System.out.println("Estado inválido. Volviendo al menú principal.");
                            pausar(600);
                            return;
                    }
                    List<Pedido> porEstado = pedidoService.listarPedidosPorEstado(ep);
                    if (porEstado.isEmpty()) System.out.println("No existen pedidos en estado " + ep);
                    else porEstado.forEach(System.out::println);
                    pausarParaContinuar();
                    break;
                default:
                    System.out.println("Opción inválida. Volviendo al menú principal.");
                    pausar(600);
                    break;
            }
        } catch (ProyectoException | IllegalArgumentException e) {
            System.err.println("ERROR: " + e.getMessage());
            pausar(800);
        }
    }

    private void pausar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pausarParaContinuar() {
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}