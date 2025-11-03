import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8]; // Vetor para armazenar as 8 notas
        double soma = 0;

        System.out.println("=== SISTEMA ESCOLAR ===");
        System.out.println("Digite as 8 notas do aluno (uma por bimestre):");

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Cálculo das médias bimestrais (neste caso, as próprias notas)
        System.out.println("\n--- Médias Bimestrais ---");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Bimestre %d: %.2f%n", (i + 1), notas[i]);
        }

        // Cálculo das médias semestrais
        double mediaSemestre1 = 0;
        double mediaSemestre2 = 0;

        for (int i = 0; i < 4; i++) {
            mediaSemestre1 += notas[i];
            mediaSemestre2 += notas[i + 4];
        }

        mediaSemestre1 /= 4;
        mediaSemestre2 /= 4;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibição dos resultados
        System.out.println("\n--- Médias Semestrais ---");
        System.out.printf("1º Semestre: %.2f%n", mediaSemestre1);
        System.out.printf("2º Semestre: %.2f%n", mediaSemestre2);

        System.out.println("\n--- Média Final ---");
        System.out.printf("Média Final Anual: %.2f%n", mediaFinal);

        // Situação do aluno (opcional)
        if (mediaFinal >= 6) {
            System.out.println("Situação: APROVADO ✅");
        } else if (mediaFinal >= 4) {
            System.out.println("Situação: RECUPERAÇÃO ⚠️");
        } else {
            System.out.println("Situação: REPROVADO ❌");
        }

        scanner.close();
    }
}
