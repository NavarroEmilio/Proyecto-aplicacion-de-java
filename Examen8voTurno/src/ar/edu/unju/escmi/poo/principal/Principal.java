package ar.edu.unju.escmi.poo.principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import ar.edu.unju.escmi.poo.dominio.*;
import ar.edu.unju.escmi.poo.collections.*;

public class Principal {
	private static int codigocliente = 0;
	private static int codigofact = 0;

    private static int generarCodigoCliente() {
        return ++codigocliente;
    }
    private static int generarCodigoFactura() {
        return ++codigofact;
    }

	public static void main(String[] args) {
		//precargar productos
		CollectionProducto.precargarProductos();
		Scanner sc = new Scanner(System.in);
		int opc = 0;
		do {
	        System.out.println("1 - Alta de cliente");
	        System.out.println("2 - Alta de factura");
	        System.out.println("3 - Mostrar clientes Mayoristas");
	        System.out.println("4 - Mostrar clientes Minoristas");
	        System.out.println("5 - Mostrar Productos");
	        System.out.println("6 - Buscar facturas de 1 cliente (se ingresa código de cliente)");
	        System.out.println("7 - Mostrar todas las facturas");
	        System.out.println("8 - Fin");
	        System.out.println("Ingrese una opción:");
	        opc = sc.nextInt();
	        switch(opc) {
	        case 1: 
            	Scanner scanner = new Scanner(System.in);

				System.out.println("Ingrese el telefono del cliente:");
	        String telefo = scanner.nextLine();

	        System.out.println("Ingrese el direccion del cliente:");
	        String dirclie = scanner.nextLine();

	        System.out.println("Elija el tipo de cliente (1 para Mayorista, 2 para Minorista):");
	        int tipoCliente = scanner.nextInt();

	        Cliente cliente;
	        if (tipoCliente == 1) {

		        System.out.println("Ingrese el cuil del cliente:");
		        Long cuilclien = scanner.nextLong();
		        
		        System.out.println("Ingrese razon social del cliente: (ingrese solo una palabra)");
		        String razonSoc = scanner.next();
	        	
	            cliente = new ClienteMayorista(generarCodigoCliente(), telefo, dirclie, cuilclien, razonSoc);
	        } else {
	        	
	        	 System.out.println("Ingrese el dni del cliente:");
			        int dniclien = scanner.nextInt();
			        
			        System.out.println("Ingrese nombre del cliente:");
			        String nombreclien = scanner.next();
	        	
	        	
	            cliente = new ClienteMinorista(generarCodigoCliente(), telefo, dirclie, dniclien, nombreclien);
	        }

	        CollectionCliente.agregarCliente(cliente);

	        System.out.println("Cliente registrado exitosamente.");
                break;
	            case 2:
	                // Código para el alta de factura
	                Scanner scprod = new Scanner(System.in);
	                
	                // Crear una lista para almacenar los detalles de la factura
	                List<Detalle> detalles = new ArrayList<>();
	                
	                // Bucle para ingresar múltiples productos
	                String continuar;
	                do {
	                    System.out.println("Ingrese el código del producto:");
	                    int codprod = scprod.nextInt();
	                    
	                    System.out.println("Ingrese la cantidad del producto:");
	                    int cant = scprod.nextInt();
	                    
	                    // Buscar el producto en la colección de productos
	                    Producto producto = CollectionProducto.buscarProducto(codprod);
	                    
	                    // Verificar si el producto fue encontrado
	                    if (producto != null) {
	                        // Crear un detalle con la cantidad y el producto, el importe se calcula automáticamente
	                        Detalle detalle = new Detalle(cant, 0, producto);
	                        detalle.calcularImporte();
	                        detalles.add(detalle);
	                    } else {
	                        System.out.println("Producto no encontrado.");
	                    }
	                    
	                    // Preguntar si quiere agregar otro producto
	                    System.out.println("¿Desea agregar otro producto? (s/n):");
	                    continuar = scprod.next();
	                } while (continuar.equalsIgnoreCase("s"));
	                
	                // Solicitar el código del cliente
	                System.out.println("Ingrese el código del cliente:");
	                int codclien = scprod.nextInt();
	                
	                // Buscar el cliente en la colección de clientes
	                Cliente clientebusc = CollectionCliente.buscarCliente(codclien);
	                
	                if (clientebusc != null) {
	                    // Crear una factura con la fecha actual, número de factura generado, los detalles y el cliente
	                    Factura factura = new Factura(LocalDate.now(), generarCodigoFactura(), detalles, clientebusc);
	                    
	                    // Agregar la factura a la colección de facturas
	                    CollectionFactura.agregarFactura(factura);
	                    
	                    System.out.println("Factura registrada exitosamente.");
	                } else {
	                    System.out.println("Cliente no encontrado.");
	                }
	                
	                break;
	            case 3:

	                CollectionCliente.mostrarClientesMayoristas();
	                break;
	            case 4:
	                System.out.println("Mostrar cliente minoristas");
	                CollectionCliente.mostrarClientesMinoristas();
	                break;
	            case 5:
	                System.out.println("Mostrar productos");
	                CollectionProducto.mostrarTodosLosProductos();
	                break;
	            case 6:
	                // Código para buscar facturas de un cliente
	            	Scanner clienfac = new Scanner(System.in);
					System.out.println("Ingrese el código del cliente:");
			        int codigoCliente = clienfac.nextInt();

			        // Buscar las facturas del cliente ingresado
			        Factura facturaCliente = CollectionFactura.buscarFacturaCliente(codigoCliente);

			        // Mostrar las facturas del cliente
			        if (facturaCliente != null) {
			            System.out.println("Facturas del cliente:");
			     
			            System.out.println(facturaCliente);
			            
			            facturaCliente.mostrarFactura();
			        } else {
			            System.out.println("No se encontraron facturas para el cliente con el código " + codigoCliente);
			        }
	                break;
	            case 7:
	                System.out.println("Mostrar todas las facturas");
	                CollectionFactura.mostrarFacturas();
	                break;
	            case 8:
	                System.out.println("Fin del programa.");
	                break;
	            default:
	                System.out.println("Opción incorrecta");
	        }
	    } while(opc != 8);
	    sc.close();

	}}
