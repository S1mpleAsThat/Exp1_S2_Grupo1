package Tiendaderopa;

import java.util.ArrayList;
import java.util.Scanner;

import Tiendaderopa.decorator.Component;
import Tiendaderopa.decorator.ProductoBase;
import Tiendaderopa.decorator.Descuento10Decorator;
import Tiendaderopa.decorator.DescuentoCategoriaDecorator;
import Tiendaderopa.command.Invoker;
import Tiendaderopa.command.Descuento10Command;
import Tiendaderopa.command.DescuentoCategoriaCommand;
/**
 *
 * @author Cristobal
 */
public class Main {

    public static void main(String[] args) {

        // Lista de productos disponibles en la tienda
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Camiseta básica", 20000, "Polera"));
        products.add(new Product("Pantalón jeans", 35000, "Pantalón"));
        products.add(new Product("Chaqueta de cuero", 80000, "Chaqueta"));
        products.add(new Product("Polerón con capucha", 30000, "Polerón"));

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
                    System.out.print("Ingrese la categoría (ej: Polera, Pantalón, Accesorio) [Enter = General]: ");
                    String category = scanner.nextLine();
                    if (category == null || category.isBlank()) category = "General";
                    products.add(new Product(name, price, category));
                    System.out.println("✅ Producto agregado exitosamente.");
                    break;

                case 2:
                    // Ver productos
                    System.out.println("\n--- Productos disponibles ---");
                    if (products.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (int i = 0; i < products.size(); i++) {
                            Product p = products.get(i);
                            System.out.println((i + 1) + ". " + p.getName() + " - $" + p.getPrice() + " [" + p.getCategory() + "]");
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
                        Product p = products.get(i);
                        System.out.println((i + 1) + ". " + p.getName() + " - $" + p.getPrice() + " [" + p.getCategory() + "]");
                    }

                    System.out.print("Seleccione el número del producto: ");
                    int productIndex = Integer.parseInt(scanner.nextLine()) - 1;

                    if (productIndex >= 0 && productIndex < products.size()) {
                        Product selectedProduct = products.get(productIndex);

                        // Submenú: elegir cómo aplicar el descuento
                        System.out.println("\nSeleccione el método de descuento:");
                        System.out.println("1. Descuento simple (%)");
                        System.out.println("2. Decorator (10% general y/o % por categoría)");
                        System.out.println("3. Command (encadenar comandos de descuento)");
                        System.out.print("Opción: ");
                        int metodo = Integer.parseInt(scanner.nextLine());

                        DiscountManager discountManager = DiscountManager.getInstance();

                        switch (metodo) {
                            case 1:
                                // Descuento simple usando método original
                                System.out.print("Ingrese el porcentaje de descuento: ");
                                double percentage = Double.parseDouble(scanner.nextLine());
                                discountManager.applyDiscount(selectedProduct, percentage);
                                System.out.println("Producto: " + selectedProduct.getName());
                                System.out.println("Precio con descuento aplicado: $" + selectedProduct.getPrice());
                                break;

                            case 2:
                                // Usar Decorator
                                boolean aplicar10 = preguntarSiNo(scanner, "¿Aplicar 10% general? (s/n): ");
                                boolean aplicarCategoria = preguntarSiNo(scanner, "¿Aplicar descuento por categoría? (s/n): ");
                                String cat = null;
                                double porcCat = 0;
                                if (aplicarCategoria) {
                                    System.out.print("Ingrese la categoría objetivo: ");
                                    cat = scanner.nextLine();
                                    System.out.print("Ingrese el porcentaje para la categoría: ");
                                    porcCat = Double.parseDouble(scanner.nextLine());
                                }

                                Component comp = new ProductoBase(selectedProduct);
                                if (aplicar10) {
                                    comp = new Descuento10Decorator(comp);
                                }
                                if (aplicarCategoria) {
                                    comp = new DescuentoCategoriaDecorator(comp, cat, porcCat);
                                }
                                double finalPrice = discountManager.aplicarDecoradores(selectedProduct, comp);
                                System.out.println("Precio final (Decorator): $" + finalPrice);
                                break;

                            case 3:
                                // Usar Command
                                Invoker invoker = new Invoker();
                                boolean cmd10 = preguntarSiNo(scanner, "¿Agregar comando 10% general? (s/n): ");
                                if (cmd10) {
                                    invoker.agregarComando(new Descuento10Command(discountManager, selectedProduct));
                                }
                                boolean cmdCat = preguntarSiNo(scanner, "¿Agregar comando por categoría? (s/n): ");
                                if (cmdCat) {
                                    System.out.print("Ingrese la categoría objetivo: ");
                                    String catCmd = scanner.nextLine();
                                    System.out.print("Ingrese el porcentaje para la categoría: ");
                                    double porcCmd = Double.parseDouble(scanner.nextLine());
                                    invoker.agregarComando(new DescuentoCategoriaCommand(discountManager, selectedProduct, catCmd, porcCmd));
                                }
                                invoker.ejecutarComandos();
                                System.out.println("Precio final (Command): $" + selectedProduct.getPrice());
                                break;

                            default:
                                System.out.println("❌ Opción inválida.");
                                break;
                        }
                    } else {
                        System.out.println("❌ Opción inválida.");
                    }
                    break;

                case 4:
                    // Eliminar producto
                    if (products.isEmpty()) {
                        System.out.println("No hay productos para eliminar.");
                        break;
                    }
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

    private static boolean preguntarSiNo(Scanner scanner, String pregunta) {
        System.out.print(pregunta);
        String resp = scanner.nextLine().trim().toLowerCase();
        return resp.equals("s") || resp.equals("si") || resp.equals("sí");
    }
}