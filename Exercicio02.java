package estruturaCase;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe um valor:");
        double a = ler.nextDouble();

        String resultado = a % 5 == 0 ? a + "é multliplo de 5!" : a + "não é multiplo de 5!";
        System.out.println(resultado);

        ler.close();
    }
}
