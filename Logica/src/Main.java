//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número:");
    double numeroUm = sc.nextDouble();

    IO.println("Digite outro número:");
    int numeroDois = sc.nextInt();

    IO.println("Segue os resultados abaixo:");

    IO.println("Adição:");
    IO.println(numeroUm + numeroDois);

    IO.println("Subtração:");
    IO.println(numeroUm - numeroDois);

    IO.println("Multiplicação:");
    IO.println(numeroUm * numeroDois);

    IO.println("Divisão:");
    IO.println(numeroUm / numeroDois);


    }
