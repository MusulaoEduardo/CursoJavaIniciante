package CURSO_GEEK.Aulas.Aula06;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Aula03 {

    public static void main(String[] args) {
        System.out.println(receberData());

    }

    static String receberData(){
        DateTimeFormatter dataSaida = DateTimeFormatter.ofPattern(
                "d 'de' MMMM 'de' yyyy", Locale.of("pt","br")
        );
        return LocalDate.now().format(dataSaida);
    }

    /*static String receberData(){
        DateTimeFormatter dataFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Data "+ LocalDate.now().format(dataFormato);
    }*/
}
