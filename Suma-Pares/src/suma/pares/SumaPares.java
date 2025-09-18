/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package suma.pares;
import java.util.Scanner;

public class SumaPares {
 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero, suma = 0;

        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = input.nextInt();

            if (numero % 2 == 0 && numero != 0) {
                suma += numero;
            }
        } while (numero != 0);

        System.out.println("La suma de los números pares es: " + suma);
    }
}