package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv6 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite a temperatura em graus Fahrenheit: ");
            double fahrenheit = Double.parseDouble(input.readLine());
            
            // Fórmula inversa: C = (5 * F - 160) / 9
            double celsius = (5 * fahrenheit - 160) / 9;
            
            System.out.printf("%.2f°F equivale a %.2f°C%n", fahrenheit, celsius);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
