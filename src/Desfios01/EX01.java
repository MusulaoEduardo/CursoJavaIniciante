package Desfios01;

import java.util.Scanner;

public class EX01 {
    public static void main(String[] args) {
        int numeroUsuario = Numero.informarNumero();
        Numero.tabuada(numeroUsuario);
    }
}

class Numero {
    static Scanner info = new Scanner(System.in);

    public static int informarNumero() {
        System.out.println("Informe um numero:");
        return info.nextInt();
    }

    public static void tabuada(int num) {
        for (int i = 1; i <= num; i++) {
            System.out.println(num + "x" + i +"="+ (num * i));
        }
    }

}
