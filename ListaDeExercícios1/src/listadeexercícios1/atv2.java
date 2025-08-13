package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv2 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite a razão da PG (q): ");
            double razao = Double.parseDouble(input.readLine());
            System.out.print("Digite o primeiro termo (a1): ");
            double a1 = Double.parseDouble(input.readLine());
            System.out.print("Digite o número do termo desejado (n): ");
            int n = Integer.parseInt(input.readLine());
            
            // Fórmula: an = a1 * q^(n-1)
            double an = a1 * Math.pow(razao, n - 1);
            System.out.printf("O termo de número %d da PG é: %.2f%n", n, an);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
