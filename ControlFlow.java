package TallerJavaControlFlow;

import java.util.Scanner;

public class ControlFlow {
    public static void supermercado() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese cuántos productos compró: ");
        int productos = scanner.nextInt();
        System.out.print("Ingrese el total de la cuenta: ");
        double total = scanner.nextDouble();
        System.out.print("¿Tiene membresía? (si/no): ");
        String membresia = scanner.next();
        if (membresia.equalsIgnoreCase("si")) {
            total = total - (total * 0.10);
        }
        if (productos > 10) {
            total = total - (total * 0.05);
        }
        System.out.println("El total de su compra es: $" + total);
    }

    public static void veterinaria(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("¿Qué tipo de animal tiene?: ");
        String animal = scanner.next();
        System.out.print("¿Qué edad tiene el animal?: ");
        int edad = scanner.nextInt();
        if (animal.equalsIgnoreCase("perro") || animal.equalsIgnoreCase("gato")){
            if (edad > 5){
                System.out.println("Se recomienda una vacunación adicional");
            }
        }
        String veterinario;
        switch (animal.toLowerCase()) {
            case "perro":
                veterinario = "especialista en perros";
                break;
            case "gato":
                veterinario = "especialista en gatos";
                break;
            case "ave":
                veterinario = "especialista en aves";
                break;
            default:
                veterinario = "especialista en animales varios";
        }
        System.out.println("Veterinario asignado: " + veterinario);
    }

    public static void parqueadero(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el tipo de vehículo (auto, moto, bicicleta): ");
        String vehiculo = scanner.next();
        System.out.print("Ingrese la hora de llegada (formato 24 horas): ");
        int hora = scanner.nextInt();
        double costo = 0;
        switch (vehiculo.toLowerCase()) {
            case "auto":
                costo = 3000;
                break;
            case "moto":
                costo = 2000;
                break;
            case "bicicleta":
                costo = 1000;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return; // termina el método si no es válido
        }
        if (hora >= 20){
            costo = costo + (costo * 0.20);
        }
        System.out.println("El costo total del parqueadero es: $" + costo);
    }

    public static void tienda(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el tipo de prenda que desea comprar (camisa, pantalón, chaqueta): ");
        String prenda = scanner.next();
        System.out.print("Ingrese la cantidad de prendas: ");
        int cantidad = scanner.nextInt();
        double precio = 0;
        switch (prenda.toLowerCase()) {
            case "camisa":
                precio = 15000;
                break;
            case "pantalón":
                precio = 60000;
                break;
            case "chaqueta":
                precio = 80000;
                break;
            default:
                System.out.println("Tipo de prenda no válido.");
                return;
        }
        double total = precio * cantidad;
        if (cantidad > 5) {
            total = total - (total * 0.15);
        }
        System.out.println("El total de su compra es: $" + total);
    }
}


