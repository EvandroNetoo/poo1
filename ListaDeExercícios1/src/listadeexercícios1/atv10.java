package listadeexercícios1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class atv10 {

    public static void main(String[] args) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Digite a quantidade de cigarros fumados por dia: ");
            int cigarrosPorDia = Integer.parseInt(input.readLine());
            System.out.print("Digite quantos anos a pessoa já fumou: ");
            int anosFumando = Integer.parseInt(input.readLine());
            
            int minutosPerdidosPorCigarro = 10;
            int totalCigarros = cigarrosPorDia * 365 * anosFumando;
            int totalMinutosPerdidos = totalCigarros * minutosPerdidosPorCigarro;
            
            // Convertendo minutos para dias
            double totalDiasPerdidos = totalMinutosPerdidos / (24.0 * 60.0);
            
            System.out.printf("Cigarros por dia: %d%n", cigarrosPorDia);
            System.out.printf("Anos fumando: %d%n", anosFumando);
            System.out.printf("Total de cigarros fumados: %d%n", totalCigarros);
            System.out.printf("Minutos de vida perdidos por cigarro: %d%n", minutosPerdidosPorCigarro);
            System.out.printf("Total de minutos de vida perdidos: %d%n", totalMinutosPerdidos);
            System.out.printf("Total de dias de vida perdidos: %.2f dias%n", totalDiasPerdidos);
        } catch (IOException error) {
            System.out.println("Erro ao ler a entrada: " + error.getMessage());
        } catch (NumberFormatException error) {
            System.out.println("Erro de formato numérico: " + error.getMessage());
        } catch (Exception error) {
            System.out.println("Erro inesperado: " + error.getMessage());
        }
    }
}
