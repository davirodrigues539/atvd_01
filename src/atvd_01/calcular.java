package atvd_01;
import java.util.Scanner;
public class calcular {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner leitor = new Scanner(System.in);

        System.out.println("Soma de Dois Números");

        // Entrada
        System.out.print("Digite o primeiro numero: ");
        int num1 = leitor.nextInt();

        System.out.print("Digite o segundo numero: ");
        int num2 = leitor.nextInt();


        int soma = num1 + num2;

        // Saida 
        System.out.println("O resultado é: " + soma);

        leitor.close();

	}

}
