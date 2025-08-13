package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv5 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite a temperatura em graus Celsius: ");
            double celsius = Double.parseDouble(input.readLine());
            
            // Fórmula: F = (9 * C + 160) / 5
            double fahrenheit = (9 * celsius + 160) / 5;
            
            System.out.printf("%.2f°C equivale a %.2f°F%n", celsius, fahrenheit);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
