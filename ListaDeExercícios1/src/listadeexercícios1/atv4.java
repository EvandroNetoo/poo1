package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv4 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite o valor do produto: R$ ");
            double valorProduto = Double.parseDouble(input.readLine());
            System.out.print("Digite o percentual de desconto (%): ");
            double percentualDesconto = Double.parseDouble(input.readLine());
            
            double valorDesconto = valorProduto * (percentualDesconto / 100);
            double novoValor = valorProduto - valorDesconto;
            
            System.out.printf("Valor original: R$ %.2f%n", valorProduto);
            System.out.printf("Desconto (%.2f%%): R$ %.2f%n", percentualDesconto, valorDesconto);
            System.out.printf("Novo valor: R$ %.2f%n", novoValor);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
