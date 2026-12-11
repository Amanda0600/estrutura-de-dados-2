package util;

import java.util.Scanner;

/** Leitura de dados do console, isolada para reaproveitar em todo o programa. */
public class Entrada {
    private static final Scanner scanner = new Scanner(System.in);

    /** Le uma linha de texto. Se a entrada acabar, devolve "0" (encerra o menu com seguranca). */
    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "0";
    }

    /** Le um inteiro; repete a pergunta enquanto a entrada for invalida. */
    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero inteiro.");
            }
        }
    }
}
