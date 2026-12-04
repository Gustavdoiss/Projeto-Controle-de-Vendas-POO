package Menus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Entrada {
    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final Scanner scanner;

    public Entrada(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            if (!scanner.hasNextLine()) {
                System.out.println("\nEntrada encerrada. Finalizando a aplicação...");
                System.exit(0);
            }
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) return texto;
            System.out.println("O campo não pode ficar vazio!");
        }
    }

    public int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException erro) {
                System.out.println("Digite um número inteiro válido!");
            }
        }
    }

    public int lerInteiroMinimo(String mensagem, int minimo) {
        while (true) {
            int valor = lerInteiro(mensagem);
            if (valor >= minimo) return valor;
            System.out.println("O valor deve ser maior ou igual a " + minimo + "!");
        }
    }

    public double lerValor(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
                if (valor >= 0) return valor;
                System.out.println("O valor não pode ser negativo!");
            } catch (NumberFormatException erro) {
                System.out.println("Digite um valor numérico válido! (ex.: 2,50)");
            }
        }
    }

    public LocalDate lerData(String mensagem) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(mensagem), FORMATO_DATA);
            } catch (DateTimeParseException erro) {
                System.out.println("Data inválida! Use o formato dd/MM/aaaa.");
            }
        }
    }

    public boolean confirmar(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem + " (S/N): ").toUpperCase();
            if (resposta.equals("S")) return true;
            if (resposta.equals("N")) return false;
            System.out.println("Responda com S ou N!");
        }
    }
}
