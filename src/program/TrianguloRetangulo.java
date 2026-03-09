package program;

public class TrianguloRetangulo {
	private double h;
	private double c1;
	private double c2;
	
	public TrianguloRetangulo(double c1, double c2) {
		this.c1 = c1;
		this.c2 = c2;
		h = 0;
	}

	public double getC1() {
		return c1;
	}

	public void setC1(double c1) {
		this.c1 = c1;
	}

	public double getC2() {
		return c2;
	}

	public void setC2(double c2) {
		this.c2 = c2;
	}

	public double CalculaArea() {
		return c1*c2/2; 
	}
	
	public double CalculaHipotenusa() {
		double h2;
		h2 = Math.pow(c1, 2) + Math.pow(c2, 2);
		h = Math.sqrt(h2);
		return h;
	}


}
