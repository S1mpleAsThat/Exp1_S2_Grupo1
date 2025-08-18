package Tiendaderopa;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Cristobal
 */
public class Main {

    public static void main(String[] args) {

        // Lista de productos disponibles en la tienda
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Camiseta básica", 20000));
        products.add(new Product("Pantalón jeans", 35000));
        products.add(new Product("Chaqueta de cuero", 80000));
        products.add(new Product("Polerón con capucha", 30000));

        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n----- SISTEMA DE PEDIDOS ONLINE -----");
            System.out.println("1. Agregar producto");
            System.out.println("2. Ver productos");
            System.out.println("3. Aplicar descuento a un producto");
            System.out.println("4. Borrar producto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    // Agregar producto
                    System.out.print("Ingrese el nombre del producto: ");
                    String name = scanner.nextLine();
                    System.out.print("Ingrese el precio del producto: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    products.add(new Product(name, price));
                    System.out.println("✅ Producto agregado exitosamente.");
                    break;

                case 2:
                    // Ver productos
                    System.out.println("\n--- Productos disponibles ---");
                    if (products.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < products.size(); i++) {
                            System.out.println((i + 1) + ". " + products.get(i).getName()
                                    + " - $" + products.get(i).getPrice());
                        }
                    }
                    break;

                case 3:
                    // Aplicar descuento a un producto
                    if (products.isEmpty()) {
                        System.out.println("No hay productos disponibles para aplicar descuento.");
                        break;
                    }

                    System.out.println("\n--- Aplicar descuento ---");
                    for (int i = 0; i < products.size(); i++) {
                        System.out.println((i + 1) + ". " + products.get(i).getName()
                                + " - $" + products.get(i).getPrice());
                    }

                    System.out.print("Seleccione el número del producto: ");
                    int productIndex = Integer.parseInt(scanner.nextLine()) - 1;

                    if (productIndex >= 0 && productIndex < products.size()) {
                        Product selectedProduct = products.get(productIndex);

                        System.out.print("Ingrese el porcentaje de descuento: ");
                        double percentage = Double.parseDouble(scanner.nextLine());

                        // Obtener instancia única del DiscountManager (Singleton)
                        DiscountManager discountManager = DiscountManager.getInstance();
                        discountManager.applyDiscount(selectedProduct, percentage);

                        System.out.println("Producto: " + selectedProduct.getName());
                        System.out.println("Precio con descuento aplicado: $" + selectedProduct.getPrice());
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 4:
                    // Eliminar producto
                    System.out.println("\n--- Eliminar producto ---");
                    for (int i = 0; i < products.size(); i++) {
                        System.out.println((i + 1) + ". " + products.get(i).getName());
                    }
                    System.out.print("Seleccione el número del producto a eliminar: ");
                    int index = Integer.parseInt(scanner.nextLine()) - 1;
                    if (index >= 0 && index < products.size()) {
                        products.remove(index);
                        System.out.println("✅ Producto eliminado.");
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema... 👋");
                    break;

                default:
                    System.out.println("❌ Opción no válida. Intente nuevamente.");
                    break;
            }

        } while (option != 5);

        scanner.close();
    }
}