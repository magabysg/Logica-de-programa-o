import java.util.Scanner;

public class IMC {

    static void main() {

        Scanner sc = new Scanner(System.in);

        IO.println("Digite seu nome:");
        String textoUm = sc.next();

        IO.println("Digite seu peso:");
        int numeroUm = sc.nextInt();

        IO.println("Digite sua altura:");
        double numeroDois = sc.nextDouble();

        IO.println(numeroUm / numeroDois * numeroDois);



    }
    }
