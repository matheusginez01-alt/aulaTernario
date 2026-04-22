package estruturaCase;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        
        Scanner ler = new Scanner(System.in);

        System.out.println("Qual o ano você quer saber se é bissexto? :");
        int ano = ler.nextInt();
        
        String resultado = ano % 4 == 0 ? "O ano :"+ ano +" é bissexto!" : "O ano :"+ ano +" não é bissexto!";
        System.out.println(resultado);
        ler.close();
    }

}
