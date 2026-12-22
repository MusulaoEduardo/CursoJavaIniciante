package CURSO_GEEK.Aulas.Aula05;

import java.util.Arrays;

public class Aula05 {

    public static void main(String[] args) {

        int [][] matriz = new int[4][6];

        for(int linhas =0; linhas< matriz.length;linhas++){
            for (int colunas=0;colunas<matriz[linhas].length;colunas++){
                matriz[linhas][colunas]=(linhas+1)*(colunas+1);
                System.out.println((linhas+1)+"*"+(colunas+1)+"="+matriz[linhas][colunas]);
//                System.out.printf("%3d",matriz[linhas][colunas]);
            }
            System.out.print("--------------------------------------------");
            System.out.println();
//            System.out.println();
        }

    }


}
