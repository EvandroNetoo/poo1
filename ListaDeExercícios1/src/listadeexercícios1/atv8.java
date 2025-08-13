package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv8 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite o valor do salário mínimo: R$ ");
            double salarioMinimo = Double.parseDouble(input.readLine());
            System.out.print("Digite o valor do salário da pessoa: R$ ");
            double salarioPessoa = Double.parseDouble(input.readLine());
            
            double quantidadeSalariosMinimos = salarioPessoa / salarioMinimo;
            
            System.out.printf("Salário mínimo: R$ %.2f%n", salarioMinimo);
            System.out.printf("Salário da pessoa: R$ %.2f%n", salarioPessoa);
            System.out.printf("A pessoa ganha %.2f salários mínimos%n", quantidadeSalariosMinimos);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
