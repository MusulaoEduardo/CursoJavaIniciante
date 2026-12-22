package CURSO_GEEK.Aulas.Aula05;

public class Aula06 {

    public static void main(String[] args) {

        int[][] matriz = new int[5][5];
        int valor = 26;
        boolean encontrou = false;
        for (int linhas = 0; linhas < matriz.length; linhas++) {
            for (int colunas = 0; colunas < matriz[linhas].length; colunas++) {
                matriz[linhas][colunas] = (linhas + 1) * (colunas + 1);
                System.out.printf("%4d", matriz[linhas][colunas]);
                if (matriz[linhas][colunas] == valor) {
                    encontrou = true;
                    System.out.println();
                    System.out.println("valor " + valor + " encontrado na posicao:" + (linhas + 1) + " " + (colunas + 1));
                }
            }
            System.out.println();

        }
        if (!encontrou){
            System.out.println("Valor " + valor +" nao encontrado");
        }

    }
}
