package Logica;

import java.util.Scanner;

public class Saída {

    static void main() {

        Scanner sc = new Scanner(System.in);

        IO.println("Escolha quatro numeros aleatorios");

        int Um = sc.nextInt();
        int Dois = sc.nextInt();
        int Tres = sc.nextInt();
        int Quatro = sc.nextInt();

        IO.println("Seu resultado:");
        IO.println(Um * Dois + Tres * Quatro);





    }
}




