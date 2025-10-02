import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double[]Notas = new Double[8];


        //Receber as notas

        System.out.println("Digite as notas do Estudante");
        for(int i = 0; i < Notas.length; i++ ){

            System.out.println("Nota" + (i + 1) + "; " );
            Notas[i]= scanner.nextDouble();

        }

        //Calcular a média do Bimestre

        double bimestral1 = (Notas[0] + Notas[1])/2;
        double bimestral2 = (Notas[2] + Notas[3])/2;
        double bimestral3 = (Notas[4] + Notas[5])/2;
        double bimestral4 = (Notas[6] + Notas[7])/2;

        // Média do Semestre

        double semestre1 = (bimestral1 + bimestral2)/2;
        double semestre2 = (bimestral3 + bimestral4)/2;

        //Média Final

        double mediaFinal = (semestre1 + semestre2)/2;


        //Exibir os resultados

        System.out.printf("1 Bimestre : %.1f%n", bimestral1);
        System.out.printf("2 Bimestre : %.1f%n", bimestral2);
        System.out.printf("3 Bimestre : %.1f%n", semestre1);
        System.out.println("________");

        System.out.printf("3 Bimestre : %.1f%n", bimestral3);
        System.out.printf("4 Bimestre : %.1f%n", bimestral4);
        System.out.printf("2 Semestre : %.1f%n", semestre2);
        System.out.println("________");
        System.out.printf("Média final: %.1f%n", mediaFinal);
        scanner.close();
    }

}
