import java.util.Arrays;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        /* System.out.println("Helo World");
         *//*int [] valores = new int [4];
        for (int  i=0;i< valores.length;i++){
            System.out.println("Informe o numero:");
            valores[i]= info.nextInt();
        }
        info.close();*//*
        int valores[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int maior = 0;
        System.out.println("Maior:" + Teste.encontarMaior(valores));
//        Teste.imprimir(valores);*/

        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

//        System.out.println(matriz[1][2]);

       /* int[][] tabela = new int[3][3];
        tabela[0][0]=10;
        tabela[0][1]=20;
        tabela[0][2]=30;
        for(int[] linha: tabela){
            for (int valor:linha){
//                System.out.println(Arrays.toString(linha));
                System.out.print(valor+ " ");
            }
            System.out.println();
        }*/

       /* int [] valor1 = {59,60,48};
        Teste.inverter(valor1);
        System.out.println(Arrays.toString(valor1));*/

        int[] arrOriginal = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] arrayInvertido = new int[arrOriginal.length];

        int[] arryInverido = new int[arrOriginal.length];
//        for (int i = 0; i <= arrayInvertido.length - 1; i++) {
//            arrayInvertido[i] = arrOriginal[arrOriginal.length - 1 - i];
//            if (arrayInvertido[i] % 2 == 0) {
//                System.out.println(arrayInvertido[i]);
//            }
//
//        }
        System.out.println(Teste.palindro(arrOriginal) ?"E palindro":"Nao e palindro");
        System.out.println(Arrays.toString(arrOriginal));


    }


}

class Teste {

    public Teste() {
    }

    public  static boolean palindro(int[] arr){
        for(int i=0; i<=arr.length/2;i++){
            if(arr[i]!=arr[arr.length-1-i]){
                return false;
            }
        }
        return  true;
    }

    public static void inverter(int[] array) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio < fim) {
            int temp = array[inicio];
            array[inicio] = array[fim];
            array[fim] = temp;
            inicio++;
            fim--;

        }

    }


    public static void imprimir(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("[" + numeros[i] + "]");
        }
    }

    public static int encontarMaior(int[] numeros) {
        int maior = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        return maior;
    }

}

