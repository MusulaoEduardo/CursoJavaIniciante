package CURSO_GEEK.Aulas.Aula06;

public class Aula04 {

    public static void main(String[] args) {
    int a =9, b=8;
    System.out.println(retornarMaior(a,b));


    }
    static int retornarMaior(int x,int y){
        if(x>y){
           return x;
        }else{
            return y;
        }
    }
}
