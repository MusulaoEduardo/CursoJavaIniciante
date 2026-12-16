package CURSO_GEEK.Aulas.Aula03;

public class Aula03 {
    public static void main(String[] args) {
        //operador ternario
        int valor = -2, numero;
        /*if(valor > 0){
            numero =valor;
        }else {
            numero=7;
        }*/
        numero = (valor > 0) ? valor : 7;
        System.out.println(numero);

    }
}
