package numerosPrimos;
import java.util.Scanner; // Importa a classe Scanner para leitura de entrada
public class NumerosPrimos {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in); //Cria o objeto Scanner para ler a entrada do usuário
		System.out.println("Digite um número inteiro positivo (limite superior 1'000'000): "); //usuario digita um numero
		int limite = 0;
        if (scanner.hasNextInt()) {
            limite = scanner.nextInt();
        } else {
            System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            scanner.close();
            return; //Encerra o programa
        }

        scanner.close();//Fecha o Scanner
        if (limite < 2) {   // Verifica se o limite é válido
            System.out.println("Não há números primos para exibir entre 2 e " + limite + ".");
            return;
        }

        System.out.println("\nNúmeros primos entre 2 e " + limite + ":");

        //Lógica para encontrar e imprimir números primos:
        for (int i = 2; i <= limite; i++) {
            boolean isPrime = true;

            //O loop de verificação vai de 2 até a raiz quadrada de i
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                	isPrime = false;
                    break; // Sai do loop interno assim que um divisor for encontrado
                }
            }

            if (isPrime) {
                System.out.printf("%d\n", i); 
            }
        }
        System.out.println(); //Imprime uma nova linha pra formatar
    }
}