package fag.objetos;

import java.util.ArrayList;
import java.util.Scanner;


public class Funcionario {
	static Scanner scan = new Scanner(System.in);
	private String nome;
	private String cargo;
	private double salario;	
	private ArrayList<Construçao>construcoesFuncionario = new ArrayList<>();
	
	public Funcionario() {
		
	}
	public Funcionario(String nome, String cargo, double salario) {
		setNome(nome);
		setCargo(cargo);
		setSalario(salario);
	}
	public void removeConstrucoes(Construçao construçao) {
		if(construcoesFuncionario.indexOf(construçao)==-1) {
			System.out.println("essa construcao nao esta cadastrada ao funcionario selecionado");
		}else {
			construcoesFuncionario.remove(construcoesFuncionario.indexOf(construçao));
		}
	}
	public void setConstrucoes(Construçao Construçao) {
		construcoesFuncionario.add(Construçao);
	}
	public ArrayList<Construçao> getConstrucoes() {
		return construcoesFuncionario;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome!=null && !nome.isBlank()){
			this.nome = nome;
		}else {
			System.out.println("nome invalido tente novamente: ");
			String escolha = scan.nextLine();
			setNome(escolha);
		}
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		if (cargo!=null && !cargo.isBlank()) {
			this.cargo = cargo;
		}else {
			System.out.println("cargo invalido tente novamente: ");
			String escolha = scan.nextLine();
			setCargo(escolha);
		}
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		if (salario>0) {
			this.salario = salario;
		}else {
			System.out.println("salario invalido tente novamente: ");
			double escolha = scan.nextInt();
			scan.nextLine();
			setSalario(escolha);
		}
	}
	public String toString() {
		return "nome: " + nome + ", cargo: " + cargo + ", salario: " + salario;
	}
	public String mostrarConsFun() {
		for (int i = 0; i < construcoesFuncionario.size(); i++) {
			return "obra: "+getConstrucoes();
		}
		return "";
	}
}
