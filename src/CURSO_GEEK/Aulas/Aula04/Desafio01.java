package CURSO_GEEK.Aulas.Aula04;

import java.util.Scanner;

public class Desafio01 {
    public static void main(String[] args) {
        Scanner info = new Scanner(System.in);
        int maior=0;
        for(int i = 0;i<3;i++){
            System.out.println("Informe um numero");
            int valor= info.nextInt();
            if(valor>maior){
                maior = valor;
            }
        }

        System.out.println("MaiorValor:"+maior);
        info.close();
    }

}
