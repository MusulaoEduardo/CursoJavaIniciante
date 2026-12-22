package CURSO_GEEK.Aulas.Aula05;

import java.util.Arrays;

public class Aula02 {

    public static void main(String[] args) {
        int numeros [] [] = new int [3][3];
        numeros [0][0] = 1;
        numeros [0][1] = 2;
        numeros [0][2] = 3;
        numeros [1][0] = 4;
        numeros [1][1] = 5;
        numeros [1][2] = 6;
        numeros [2][0] = 7;
        numeros [2][1] = 8;
        numeros [2][2] = 9;

        for (int i=0;i< numeros.length;i++){
            for(int j =0 ; j<numeros.length;j++){
                System.out.println(Arrays.asList(numeros[j][i]));
            }
        }

        for (int linhas =0; linhas<numeros.length;linhas++){
            for (int colunas =0; colunas<numeros[linhas].length;colunas++){
                System.out.printf("%4d",numeros[linhas][colunas]);
            }
            System.out.println();
        }


    }




}
