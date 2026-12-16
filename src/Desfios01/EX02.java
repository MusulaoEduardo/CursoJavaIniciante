package Desfios01;

import java.util.Scanner;

public class EX02 {
    public static void main(String[] args) {
        System.out.println("SOMAS DOS MULTIPLOS DE 3 E 5");
        Multiplos m  = new Multiplos();
        m.encontrar();

    }
}
class Multiplos{
    static Scanner info = new Scanner(System.in);

    public void encontrar(){
        int soma=0;
        for (int i =0;i<=999;i++){
            if (i%3==0||i%5==0){
                soma+=i;
            }
        }
        System.out.println(soma);
    }



}
