/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actualizar.stock;
import java.util.Scanner;

public class ActualizarStock {

    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el stock actual del producto: ");
        int stock = input.nextInt();

        System.out.print("Ingrese la cantidad vendida: ");
        int vendida = input.nextInt();

        System.out.print("Ingrese la cantidad recibida: ");
        int recibida = input.nextInt();

        int nuevoStock = actualizarStock(stock, vendida, recibida);

        System.out.println("El nuevo stock del producto es: " + nuevoStock);
    }
}