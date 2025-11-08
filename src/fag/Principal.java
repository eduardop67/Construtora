package fag;

import java.util.ArrayList;
import java.util.Scanner;

import fag.objetos.*;

public class Principal {

static Scanner scan = new Scanner(System.in);
static ArrayList<Funcionario>funcionarios = new ArrayList<>();
static ArrayList<Construçao>construcoes = new ArrayList<>();

	public static void main(String[] args) {
		funcionarios.add(new Funcionario("joao","pedreiro",600));
		funcionarios.add(new Funcionario("pedro","engenheiro",1000));
		construcoes.add(new Construçao("predio","rua jorge da silva","19/11/2018"));
		construcoes.add(new Construçao("empire state","nova iorque","11/09/2001"));
		mostrarMenu();
	}
	public static void mostrarMenu() {
		int escolha=0;
		do {
			System.out.println("----menu principal----");
			System.out.println("1-mostrar menu dos funcionarios");
			System.out.println("2-mostar menu das construções");
			System.out.println("3-sair");
			escolha = scan.nextInt();
			scan.nextLine();
			verificarEscolhaMenu(escolha);
		}while(escolha!=3);
	}
	public static void verificarEscolhaMenu(int escolha) {
		switch (escolha) {
		case 1: {
			mostrarMenuFuncionario();
			break;
		}
		case 2: {
			mostrarMenuConstrucao();
			break;
		}
		default:
			if(escolha!=3) {
				System.out.println("selecione uma opcao valida");
				break;
			}
			break;
		}
	}
	
	
	
	
	
	
	public static void mostrarMenuConstrucao() {
		int escolha = 0;
		do {
			System.out.println("----menu construção----");
			System.out.println("1-cadastrar construção");
			System.out.println("2-listar construções");
			System.out.println("3-remover construção");
			System.out.println("4-adicionar construção a um funcionario");
			System.out.println("5-remover construcao de um funcionario");
			System.out.println("6-sair");
			escolha=scan.nextInt();
			scan.nextLine();
			verificarEscolhaConstrucao(escolha);
		}while(escolha!=6);
	}
	public static void verificarEscolhaConstrucao(int escolha) {
		switch (escolha) {
		case 1: {
			cadastrarConstrucao();
			break;
		}
		case 2: {
			listarConstrucoes();
			break;
		}
		case 3: {
			removerConstrucao();
			break;
		}
		case 4: {
			adicionarConsFun();
			break;
		}
		case 5: {
			removerConsFun();
			break;
		}
		default:
			if(escolha!=6) {
				System.out.println("digite uma opcao valida");
				break;
			}
			break;
		}
	}
	public static void cadastrarConstrucao() {
		Construçao construcao = new Construçao();
		System.out.println("digite o nome da obra: ");
		construcao.setNomeObra(scan.nextLine());
		System.out.println("digite o endereco: ");
		construcao.setEndereco(scan.nextLine());
		System.out.println("digite a data de inicio. formato: DD/MM/AA: ");
		construcao.setDataInicio(scan.nextLine());
		construcoes.add(construcao);
		System.out.println("construçao adicionada com sucesso!");
	}
	public static void listarConstrucoes() {
		for (int i = 0; i < construcoes.size(); i++) {
			System.out.printf("%d - ",i+1);
			System.out.println(construcoes.get(i));
			System.out.println(construcoes.get(i).mostrarFunCon());
		}
	}
	public static void removerConstrucao() {
		listarConstrucoes();
		System.out.println("qual construcao deseja remover: ");
		int escolha = scan.nextInt();
		scan.nextLine();
		for (int i = 0; i < funcionarios.size(); i++) {
			funcionarios.get(i).removeConstrucoes(construcoes.get(escolha-1));
		}
		construcoes.remove(escolha-1);
		System.out.println("construcao removida com sucesso!");
		
	}
	public static void adicionarConsFun() {
		listarConstrucoes();
		System.out.println("selecione qual construcao deseja manejar");
		int escolhaC=scan.nextInt();
		scan.nextLine();
		listarFuncionarios();
		System.out.println("digite qual funcionario deseja adicionar a construcao");
		int escolhaF=scan.nextInt();
		scan.nextLine();
		construcoes.get(escolhaC-1).setFuncionarios(funcionarios.get(escolhaF-1));
		funcionarios.get(escolhaF-1).setConstrucoes(construcoes.get(escolhaC-1));
	}
	public static void removerConsFun() {
		listarConstrucoes();
		System.out.println("selecione qual construcao deseja manejar");
		int escolhaC=scan.nextInt();
		scan.nextLine();
		listarFuncionarios();
		System.out.println("digite qual funcionario deseja remover da construcao");
		int escolhaF=scan.nextInt();
		scan.nextLine();
		construcoes.get(escolhaC-1).removeFuncionarios(funcionarios.get(escolhaF-1));
		funcionarios.get(escolhaF-1).removeConstrucoes(construcoes.get(escolhaC-1));
	}
	
	
	
	
	
	
	public static void mostrarMenuFuncionario() {
		int escolha=0;
		do {
			System.out.println("----menu funcionario----");
			System.out.println("1-cadastrar funcionario");
			System.out.println("2-listar funcionarios");
			System.out.println("3-remover funcionario");
			System.out.println("4-adicionar funcionario a construcao");
			System.out.println("5-remover funcionario a construcao");
			System.out.println("6-sair");
			escolha = scan.nextInt();
			scan.nextLine();
			verificarEscolhaFuncionario(escolha);
		}while (escolha!=6);
	}
	public static void verificarEscolhaFuncionario(int escolha) {
		switch (escolha) {
		case 1: {
			cadastrarFuncionario();
			break;
		}
		case 2: {
			listarFuncionarios();
			break;
		}
		case 3: {
			removerFuncionario();
			break;
		}
		case 4: {
			adicionarFunCons();
			break;
		}
		case 5: {
			removerFunCons();
			break;
		}
		default:
			if(escolha!=6) {
				System.out.println("escolha uma opcao valida");
				break;
			}
			break;
		}
	}
	public static void cadastrarFuncionario() {
		Funcionario funcionario = new Funcionario();
		System.out.println("digite o nome: ");
		funcionario.setNome(scan.nextLine());
		System.out.println("digite o cargo: ");
		funcionario.setCargo(scan.nextLine());
		System.out.println("digite o salario: ");
		funcionario.setSalario(scan.nextDouble());
		scan.nextLine();
		funcionarios.add(funcionario);
		System.out.println("funcionario adicionado com sucesso!");
	}
	public static void listarFuncionarios() {
		for (int i = 0; i < funcionarios.size(); i++) {
			System.out.printf("%d - ",i+1);
			System.out.println(funcionarios.get(i));
			System.out.println(funcionarios.get(i).mostrarConsFun());
		}
	}
	public static void removerFuncionario() {
		listarFuncionarios();
		System.out.println("qual funcionario deseja remover?: ");
		int escolha=scan.nextInt();
		scan.nextLine();
		for (int i = 0; i < construcoes.size(); i++) {
			construcoes.get(i).removeFuncionarios(funcionarios.get(escolha-1));
		}
		funcionarios.remove(escolha-1);
		System.out.println("funcionario removido com sucesso!");
		
	}
	public static void adicionarFunCons() {
		listarFuncionarios();
		System.out.println("selecione qual funcionario deseja manejar");
		int escolhaF=scan.nextInt();
		scan.nextLine();
		listarConstrucoes();
		System.out.println("digite qual contrucao deseja adicionar ao funcionario");
		int escolhaC=scan.nextInt();
		scan.nextLine();
		funcionarios.get(escolhaF-1).setConstrucoes(construcoes.get(escolhaC-1));
		construcoes.get(escolhaC-1).setFuncionarios(funcionarios.get(escolhaF-1));
	}
	public static void removerFunCons() {
		listarFuncionarios();
		System.out.println("selecione qual funcionario deseja manejar");
		int escolhaF=scan.nextInt();
		scan.nextLine();
		listarConstrucoes();
		System.out.println("digite qual contrucao deseja remover do funcionario");
		int escolhaC=scan.nextInt();
		scan.nextLine();
		funcionarios.get(escolhaF-1).removeConstrucoes(construcoes.get(escolhaC-1));
		construcoes.get(escolhaC-1).removeFuncionarios(funcionarios.get(escolhaF-1));
	}
}
