package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv7 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite o valor da variável A: ");
            double a = Double.parseDouble(input.readLine());
            System.out.print("Digite o valor da variável B: ");
            double b = Double.parseDouble(input.readLine());
            
            System.out.printf("Valores antes da troca: A = %.2f, B = %.2f%n", a, b);
            
            // Troca dos valores usando uma variável auxiliar
            double temp = a;
            a = b;
            b = temp;
            
            System.out.printf("Valores após a troca: A = %.2f, B = %.2f%n", a, b);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
