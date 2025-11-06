package Medina.example;

import java.util.Scanner;

public class Binario {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);


            System.out.print("Ingresa un número entero: ");
            int numero = scanner.nextInt();


            String binario = Integer.toBinaryString(numero);


            System.out.println("El número " + numero + " en binario es: " + binario);

            scanner.close();


    }
}
