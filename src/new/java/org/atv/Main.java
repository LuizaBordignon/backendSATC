package org.atv;

import java.util.Scanner;

public class Main {
    public static void  main(String[] args) {
        Scanner scanner = new Scanner((System.in));

        System.out.println("Quantos alunos serão cadastrados?: ");
        int alunos = scanner.nextInt();
        scanner.nextLine();

        String[] nomes = new String[alunos];
        double[] medias = new double[alunos];

        for (int i = 0; i < alunos ; i++){
            System.out.println("Aluno" + (i + 1));

            System.out.println("Nome: ");
            nomes[i] = scanner.nextLine();

            System.out.print("Nota 1: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Nota 2: ");
            double nota2 = scanner.nextDouble();

            System.out.print("Nota 3: ");
            double nota3 = scanner.nextDouble();

            scanner.nextLine();

            medias[i] = (nota1 + nota2 + nota3) / 3;

        }
        System.out.println("Lista de Alunos");
        for (int i = 0; i < alunos; i++) {
            System.out.printf("%s - Média: %.2f%n", nomes[i], medias[i]);
        }
    }
}
