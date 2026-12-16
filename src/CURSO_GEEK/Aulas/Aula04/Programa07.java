package CURSO_GEEK.Aulas.Aula04;

import java.util.Scanner;

public class Programa07 {
    public static void main(String[] args) {
        Scanner info = new Scanner(System.in);
        int idade =1;
        while(idade>0){
            System.out.println("Informe seu nome:");
            String nome = info.nextLine();

            System.out.println("Informe sua Idade:");
            idade = Integer.parseInt(info.nextLine());
            System.out.println("Nome:"+nome+"| Idade:"+idade);
        }
        info.close();
        System.out.println("[---]");
    }
}
