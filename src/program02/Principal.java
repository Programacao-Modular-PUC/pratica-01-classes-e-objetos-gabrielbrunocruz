package program02;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Pessoa[]vet = new Pessoa[10];
		
		System.out.println("Digite seu nome: ");
		String nome = sc.nextLine();
		
		System.out.println("Digite seu sobrenome: ");
		String sobrenome = sc.nextLine();
		
		System.out.println("Digite sua idade: ");
		int idade = sc.nextInt();
		
		System.out.println("Digite sua altura: ");
		double altura = sc.nextDouble();
		
		System.out.println("Digite seu peso: ");
		double peso = sc.nextDouble();
		
		System.out.println("Digite sua data de nascimento: ");
		System.out.println("Dia: ");
		int dia = sc.nextInt();
		
		System.out.println("Mes: ");
		int mes = sc.nextInt();
		
		System.out.println("Ano: ");
		int ano = sc.nextInt();
		
		Data data = new Data(dia,mes,ano);
		
		Pessoa p = new Pessoa(nome,sobrenome,idade,altura,peso,data);
		
		double imc = p.calculaImc();
		
		System.out.printf("Seu imc é de %.2f e sua classificação é: %s",imc,p.informaObesidade());
		
		
		
		
		
		
		
		
		sc.close();

	}

}
