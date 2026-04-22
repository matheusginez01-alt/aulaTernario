package estruturaCase;

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        
        Scanner ler = new Scanner(System.in);

        System.out.println("Faz quantos anos que você trabalha na empresa ? :");
        int anos = ler.nextInt();

        System.out.println("Qual o valor do seu salário ? :");
        double salario = ler.nextDouble();

        String resultado = anos <= 3 ? "Seu salário com o bônus de 5% é :"+(salario+(salario*0.05)) 
                                     : "Seu salário com o bônus de 7% é :"+(salario+(salario*0.07));
        System.out.println(resultado);

        ler.close();
    }
    
}
