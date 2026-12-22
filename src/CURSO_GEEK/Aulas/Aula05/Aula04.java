package CURSO_GEEK.Aulas.Aula05;

import java.util.Arrays;
import java.util.Scanner;

public class Aula04 {

    public static void main(String[] args) {

       // 2. Faça um programa que leia uma matriz 4 x 4, conte e escreva quantos valores maiores que 10
        // ela possui.
        Scanner info = new Scanner(System.in);
//        int[][] matriz = new int[4][4];
        int contador=0;
        int[][] matriz = {
                { 1,  2,  3,  4},
                { 5,  6,  7,  8},
                { 9, 10, 11, 12},
                {13, 14, 15, 16}
        };

//        for (int linhas =0; linhas<matriz.length;linhas++){
//            for(int colunas=0;colunas<matriz[linhas].length;colunas++){
//                System.out.println("Informe numeros:");
//                matriz[linhas][colunas]=info.nextInt();
//                if (matriz[linhas][colunas]>10){
//                    contador++;
//                }
//            }
//        }
//        System.out.println("Quantidade maior que 10:"+contador);


        for (int linhas =0; linhas<matriz.length;linhas++){
            for(int colunas=0;colunas<matriz[linhas].length;colunas++){
                if (matriz[linhas][colunas]>10){
                    contador+=1;
                }
                System.out.printf("%4d",matriz[linhas][colunas]);
            }
            System.out.println();
        }
        System.out.println("Quantidade maior que 10:"+contador);
        info.close();

    }


}
