
import java.util.Scanner;

public class App {
    public static void main(String[] args) 
    {
        //Constante del impuesto.
        final double TASA_IMPUESTO = 0.15; 

        //Scannner para leer desde consola.
        Scanner sc = new Scanner(System.in);

        System.out.println("===Calculadora de compra");

        //Entrada del precio.
        System.out.println("Ingrese el precio del articulo: ");

        var precio = sc.nextDouble();

        //Cantidad de articulos
        System.out.println("¿Cuantos articulos son?: ");
        var cantidad = sc.nextInt();

        //Pago del cliente.
        System.out.println("Ingrese la cantidad a pagar: ");
        var pago = sc.nextDouble();

        //Salto de linea.
        sc.nextLine();


        //Calculos
        var total = precio * cantidad;
        var impuesto = total * TASA_IMPUESTO;
        var totalCompra = total + impuesto;
        var cambio = pago - totalCompra;

        //Salida con 2 decimales.
        System.out.println("\n===Resumen de compra===");
        System.out.printf("Total: $%.2f%n", total);
        System.out.printf("Impuesto (%.0f%%): $%.2f%n", TASA_IMPUESTO * 100, impuesto);
        System.out.printf("Total de la compra: $%.2f%n", totalCompra);
        System.out.printf("Cantidad pagada: $%.2f%n", pago);
        if (cambio < 0)
        {
            System.out.println("Falta dinero: $%.2f%. No se puede procesar la venta.%n");

        }
        else
        {
            System.out.printf("Cambio: $%.2f%n", cambio);
        }


        //Cerrar scanner
        sc.close();
    }

}
