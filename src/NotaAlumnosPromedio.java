import javax.swing.*;

public class NotaAlumnosPromedio {
    public static void main(String[] args) {

        double sumaTotal = 0;
        double notaMayorCinco = 0;
        double notaMenorCuatro = 0;
        double notaIgualUno = 0;
        double count = 0;
        double promedioMayorCinco = 0;
        double promedioMenorCuatro = 0;
        double countOne = 0;
        double countTotal = 0;
        double countTwo = 0;
        double promedioTotal = 0;



        int i;
        for(i = 0; i < 6; i++){

            String nota = JOptionPane.showInputDialog("Ingrese la nota final correspondiente del alumno");

            if(nota == null){
                JOptionPane.showMessageDialog(null, "Se ha cancelado el proceso.");
                return;
            }

            // Aquí paso la nota de tipo String a Double
            double notaInt = Double.parseDouble(nota);

            countTotal = countTotal + 1;
            sumaTotal = notaInt + sumaTotal;
            promedioTotal = sumaTotal / countTotal;


            if(notaInt > 5 ){
                countTwo = countTwo + 1;
                notaMayorCinco = notaInt + notaMayorCinco;
                promedioMayorCinco = notaMayorCinco / countTwo;
            }

            if(notaInt < 4){
                count = count + 1;
                notaMenorCuatro = notaInt + notaMenorCuatro;
                promedioMenorCuatro = notaMenorCuatro / count;
            }

            if(notaInt == 1){
                notaIgualUno = notaInt + notaIgualUno;
                countOne = countOne + 1;

            }

            if(notaInt == 0){
                JOptionPane.showMessageDialog(null, "Error: la nota 0 no es válida. Fin del programa.");
                return;
            }

            JOptionPane.showMessageDialog(null, "El promedio total es de: " + promedioTotal);

            JOptionPane.showMessageDialog(null, "El promedio de las notas superiores a 5 es: " + promedioMayorCinco);

            JOptionPane.showMessageDialog(null, "El promedio de las notas inferiores a 4 es: " + promedioMenorCuatro);

            JOptionPane.showMessageDialog(null, "La cantidad de notas de valor 1 es: " + countOne);

        }









    }
}
