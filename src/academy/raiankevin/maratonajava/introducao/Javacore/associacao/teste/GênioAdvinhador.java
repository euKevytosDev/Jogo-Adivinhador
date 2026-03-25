package academy.raiankevin.maratonajava.introducao.Javacore.associacao.teste;

import java.util.Scanner;

public class GênioAdvinhador {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("O grande software de previsão do futuro");
        System.out.println("DIGITE SUA PERGUNTA E EU RESPONDEREI SINCERAMENTE COM SIM OU NÃO!");
        String pergunta = input.nextLine();
        if (pergunta.charAt(0) == ' '){
            System.out.println("Sim");
        } else {
            System.out.println("Não");
        }

    }
}
