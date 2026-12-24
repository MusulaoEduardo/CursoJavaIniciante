package CURSO_GEEK.Aulas.Aula05;

public class Desafio01 {
    public static void main(String[] args) {
        int sala[][] = {
                {0, 1, 1, 0, 0},
                {1, 1, 1, 1, 1},
                {0, 0, 0, 1, 0},
                {1, 0, 1, 0, 1}
        };

        System.out.println(contarLivres(sala));
        System.out.println(fileiraMaisVazia(sala));
//        System.out.println(reservar(sala,1,2));
//        System.out.println(reservar(sala,3,2));
//        System.out.println(reservar(sala,3,2));
        System.out.println("-----------------------------------------");
        System.out.println(temLugarJuntos(sala,3));
    }

    static int contarLivres(int[][] sala) {
        int contarLivres = 0;
        for (int linhas = 0; linhas < sala.length; linhas++) {
            for (int valores = 0; valores < sala[linhas].length; valores++) {
                if (sala[linhas][valores] == 0) {
                    contarLivres++;
                }
            }
        }
        return contarLivres;
    }

    static int fileiraMaisVazia(int[][] sala) {
        int maisVazia = 0;
        int maiorQuantidade = -1;
        for (int linhas = 0; linhas < sala.length; linhas++) {
            int contador = 0;
            for (int valores = 0; valores < sala[linhas].length; valores++) {
                if (sala[linhas][valores] == 0) {
                    contador++;
                }
            }
            if (contador > maiorQuantidade) {
                maisVazia = linhas;
                maiorQuantidade = contador;
            }
        }
        return maisVazia + 1;
    }

    static boolean reservar(int[][] sala, int fileira, int assento) {
        int linha = fileira-1;
        int coluna = assento-1;

        if (linha<0 || linha>= sala.length){
            return false;
        }
        if (coluna<0 || coluna>= sala[linha].length){
            return false;
        }

        if (sala[linha][coluna]==0){
            sala[linha][coluna]=1;
            return true;
        }
        if (sala[linha][coluna]==1){
            return false;
        }
        return false;
    }



    static boolean temLugarJuntos(int[][] sala,int quantidade){
        for(int linha = 0;linha< sala.length;linha++){
            int contador=0;
            for(int valor =0;valor<sala[linha].length;valor++){
                if (sala[linha][valor]==0){
                    contador++;
                }else{
                    contador=0;
                }
                if (contador >= quantidade) return true;
            }
        }
        return false;
    }

}
