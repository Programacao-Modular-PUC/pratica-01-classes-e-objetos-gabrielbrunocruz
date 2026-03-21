package program02;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Pessoa[] pessoas = new Pessoa[10];

		for (int i = 0; i < 10; i++) {

			System.out.println("Digite seu nome: ");
			String nome = sc.nextLine();

			System.out.println("Digite seu sobrenome: ");
			String sobrenome = sc.nextLine();

			if (i > 0 && nome.equalsIgnoreCase(pessoas[i - 1].getNome())
					&& sobrenome.equalsIgnoreCase(pessoas[i - 1].getSobrenome())) {
				break;
			}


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
			sc.nextLine(); // consumir a quebra de linha

			Data data = new Data(dia, mes, ano);

			pessoas[i] = new Pessoa(nome, sobrenome, altura, peso, data);

		}

		sc.close();

		for (int i = 0; i < 10; i++) {
			if (pessoas[i] == null) {
				break;
			}
				System.out.println("Cadastro: " + i + 1);
				System.out.printf("Nome completo: %s %s\n", pessoas[i].getNome(), pessoas[i].getSobrenome());
				System.out.printf("Nome de referência: %s, %s\n", pessoas[i].getSobrenome(),
						pessoas[i].getNome().toUpperCase());
				System.out.printf("Idade: %d\n", pessoas[i].calculaIdade());
				System.out.printf("Peso: %.2f\n", pessoas[i].getPeso());
				System.out.printf("Altura: %.2f\n", pessoas[i].getAltura());
				System.out.printf("IMC %.2f\n", pessoas[i].calculaImc());
				System.out.printf("Classificação: %s\n", pessoas[i].informaObesidade());

		}

	}

}
