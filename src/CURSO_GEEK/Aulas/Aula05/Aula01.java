package CURSO_GEEK.Aulas.Aula05;

public class Aula01 {
    //aula de vetor
    /*Desafio 03: Percorrer um vetor
Crie um programa que declare um vetor de inteiros com estes valores: {4, 8, 15, 16, 23, 42}. Percorra o vetor e faça duas coisas:
Mostre todos os elementos, um por linha.
Calcule e mostre a soma de todos os elementos.*/
    public static void main(String[] args) {
        int [] valores= {4, 8, 15, 16, 23, 42};
        int soma=0;
        for (int i=0;i< valores.length;i++){
            soma += valores[i];
        }
        System.out.println("soma:"+soma);



    }


}
