package fag.objetos;

import java.util.ArrayList;
import java.util.Scanner;

public class Construçao {
	static Scanner scan = new Scanner(System.in);
	private ArrayList<Funcionario>funcionariosObra = new ArrayList<>();
	private String nomeObra;
	private String endereco;
	private String dataInicio;
	
	public Construçao() {
		
	}
	public Construçao(String nomeObra, String endereco, String dataInicio) {
		setNomeObra(nomeObra);
		setEndereco(endereco);
		setDataInicio(dataInicio);
	}
	public void removeFuncionarios(Funcionario funcionario) {
		if(funcionariosObra.indexOf(funcionario)==-1) {
			System.out.println("esse funcionario nao esta cadastrado a construcao selecionado");
		}else {
			funcionariosObra.remove(funcionariosObra.indexOf(funcionario));
		}
	}
	public void setFuncionarios(Funcionario funcionario) {
		funcionariosObra.add(funcionario);
	}
	public ArrayList<Funcionario> getFuncionarios() {
		return funcionariosObra;
	}

	public String getNomeObra() {
		return nomeObra;
	}

	public void setNomeObra(String nomeObra) {
		if (nomeObra!=null && !nomeObra.isBlank()) {
			this.nomeObra = nomeObra;
 		}else {
 			System.out.println("nome invalido tente novamente: ");
 			String escolha = scan.nextLine();
 			setNomeObra(escolha);
 		}
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		if (endereco!=null && !endereco.isBlank()) {
			this.endereco = endereco;
		}else {
			System.out.println("endereco invalido tente novamente: ");
			String escolha = scan.nextLine();
			setEndereco(escolha);
		}
	}

	public String getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(String dataInicio) {
		if (dataInicio!=null && !dataInicio.isBlank()) {
			this.dataInicio = dataInicio;
		}else {
			System.out.println("data invalida ou fora de formatacao, DD/MM/AA");
			String escolha = scan.nextLine();
			setDataInicio(escolha);
		}
	}
	public String toString() {
		return "nome da obra: " + nomeObra + ", endereco: " + endereco+ ", dataInicio: " + dataInicio;
	}
	public String mostrarFunCon() {
		for (int i = 0; i < funcionariosObra.size(); i++) {
			return "funcionario: "+getFuncionarios();
		}
		return "";
	}
	

}
