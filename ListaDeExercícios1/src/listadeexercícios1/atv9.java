package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv9 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite a quantidade de km percorridos: ");
            double kmPercorridos = Double.parseDouble(input.readLine());
            System.out.print("Digite a quantidade de dias de aluguel: ");
            int diasAluguel = Integer.parseInt(input.readLine());
            
            double custoPorDia = 60.00;
            double custoPorKm = 0.15;
            
            double custoTotal = (diasAluguel * custoPorDia) + (kmPercorridos * custoPorKm);
            
            System.out.printf("Quantidade de dias: %d%n", diasAluguel);
            System.out.printf("Quilômetros percorridos: %.2f km%n", kmPercorridos);
            System.out.printf("Custo por dia: R$ %.2f%n", custoPorDia);
            System.out.printf("Custo por km: R$ %.2f%n", custoPorKm);
            System.out.printf("Valor total a pagar: R$ %.2f%n", custoTotal);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
