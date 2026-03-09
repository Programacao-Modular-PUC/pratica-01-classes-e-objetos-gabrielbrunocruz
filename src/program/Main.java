package program;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double c1,c2,h,area;
		System.out.println("Digite o cateto1: ");
		c1 = sc.nextDouble();
		System.out.println("Digite o cateto2: ");
		c2 = sc.nextDouble();
		TrianguloRetangulo triangle = new TrianguloRetangulo(c1,c2);
		h = triangle.CalculaHipotenusa();
		area = triangle.CalculaArea();
		System.out.println("A area é igual a:"+ area);
		System.out.println("A hipotenusa è igual a:"+ h);
		
		sc.close();

	}
	

}
