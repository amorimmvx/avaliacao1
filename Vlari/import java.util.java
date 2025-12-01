import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8];

        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias
        double primeiroSemestre = (notas[0] + notas[1] + notas[2] + notas[3]) / 4.0;
        double segundoSemestre  = (notas[4] + notas[5] + notas[6] + notas[7]) / 4.0;

        double mediaFinal = (primeiroSemestre + segundoSemestre) / 2.0;

        // Saída formatada
        System.out.println("\n---------------- RESULTADOS ----------------");

        System.out.println("1º Bimestre: " + notas[0]);
        System.out.println("2º Bimestre: " + notas[1]);
        System.out.println("3º Bimestre: " + notas[2]);
        System.out.println("4º Bimestre: " + notas[3]);
        System.out.println("1º Semestre: " + primeiroSemestre);
