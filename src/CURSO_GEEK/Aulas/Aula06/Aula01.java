package CURSO_GEEK.Aulas.Aula06;

import CURSO_GEEK.Aulas.Aula05.Aula06;

import java.util.Scanner;

public class Aula01 {
    static String[] frutas;
    static Scanner info = new Scanner(System.in);


    public static void main(String[] args) {
        int qtd;
        System.out.println("Quantidade de frtas para cadastar:");
        qtd = Integer.parseInt(info.nextLine());
        cadastrarDados(qtd);
        mostraDados(qtd);
    }

    static public void cadastrarDados(int qtd) {
        frutas = new String[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.println("Infomre a " + (i + 1) + " fruta:");
            frutas[i] = info.nextLine();
        }
        info.close();
    }

    static void mostraDados(int qtd) {
        for (int i = (qtd-1); i >= 0; i--) {
            System.out.println(frutas[i]);
        }
    }

}
