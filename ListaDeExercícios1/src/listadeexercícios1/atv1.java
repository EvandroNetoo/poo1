package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv1 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Digite a razão da PA: ");
            double razao = Float.parseFloat(input.readLine());
            
            System.out.print("Digite o primeiro termo (a1): ");
            double a1 = Float.parseFloat(input.readLine());
            System.out.print("Digite o número do termo desejado (n): ");
            int n = Integer.parseInt(input.readLine());
            double an = a1 + (n - 1) * razao;
            System.out.printf("O termo de número %d da PA é: %.2f%n", n, an);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
    
}
