package program02;

import java.util.Calendar;

public class Pessoa {
	private String nome;
	private String sobrenome;
	private int idade;
	private double altura;
	private double peso;
	private double imc;
	private Data data_nascimento;
	
	public Pessoa(String nome, String sobrenome, double altura, double peso, Data data) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.altura = altura;
		this.peso = peso;
		data_nascimento = data;
		idade = calculaIdade();
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getSobrenome() {
		return sobrenome;
	}
	
	public void setSobrenome(String sobrenome) {
		this.sobrenome = sobrenome;
	}
	
	public int getIdade() {
		return idade;
	}
	
	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	public double getPeso() {
		return peso;
	}
	
	public void setPeso(double peso) {
		this.peso = peso;
	}
	public double getImc() {
		return imc;
	}
	public double calculaImc() {
		imc = peso / Math.pow(altura, 2);
		return imc;
	}


	public String informaObesidade() {
		if(imc<18.5) {
			return "Abaixo do peso";
		}else if(imc<=24.9) {
			return "Peso normal";
		}else if(imc<=29.9) {
			return "Sobrepeso";
		}else if(imc<=34.9) {
			return "Obesidade de grau 1";
		}else if(imc<=39.9) {
			return "Obesidade de grau 2";
		}
		else {
			return "obesidade de grau 3";
		}
	}
	public int calculaIdade() {
		Calendar c = Calendar.getInstance();
		int anoAtual = c.get(Calendar.YEAR);
		int mesAtual = c.get(Calendar.MONTH)+1;
		int diaAtual = c.get(Calendar.DAY_OF_MONTH);
		int idade =0 ;
		if(mesAtual<data_nascimento.getMes()) {
			idade = anoAtual-data_nascimento.getAno()-1;
			return idade;
			
		}
		else if(mesAtual == data_nascimento.getMes() && diaAtual<data_nascimento.getDia()) {
			idade = anoAtual-data_nascimento.getAno()-1;
			return idade;
		}
		else {
			idade = anoAtual-data_nascimento.getAno();
			return idade;
		}
	}
	

}
