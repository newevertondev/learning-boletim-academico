package main;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		
		try (Scanner scan = new Scanner(System.in)) {
			String nome;
			int nota1, nota2, nota3;
			
			System.out.println("-------------- Dados do Aluno! --------------");
			System.out.println("Digite apenas o primeiro nome do aluno: ");
			nome = scan.next();
			
			System.out.println("Digite a primeira nota: ");
			nota1 = scan.nextInt();
			
			System.out.println("Digite a segunda nota: ");
			nota2 = scan.nextInt();
			
			System.out.println("Digite a terceira nota: ");
			nota3 = scan.nextInt();
			
			Aluno objetoAluno;
			objetoAluno = new Aluno(nome, nota1, nota2, nota3);
			
			System.out.println("-------------- Boletim Final! --------------");
			System.out.println("Aluno " + objetoAluno.RetornaNome() + objetoAluno.ResultadoFinal());
		}
	}

}
