package Desfios01;

import java.util.Scanner;

public class EX03 {
    public static void main(String[] args) {
        Triangulo t = new Triangulo();
        t.informarNumero();

    }
}

class Triangulo {
    Scanner info = new Scanner(System.in);

    public void informarNumero() {
        int num = 0;
        do {
            System.out.println("Informe um numero de 1 a 8:");
            num = info.nextInt();
        } while (num < 1 || num > 8);

        for (int i = 0; i < num; i++) {
            for (int j = 0; j < num - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k <= i; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }


}
