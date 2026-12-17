package CadastroFinal.Arquitetura.viewClientes;

import CadastroFinal.Arquitetura.ControllerClientes.ControllerClientes;
import CadastroFinal.Arquitetura.clientes.Cliente;

import java.util.Scanner;

public class visualizacao {
private final ControllerClientes controller;
private final Scanner scanner;

public visualizacao(ControllerClientes controller, Scanner scanner) {
    this.controller = controller;
    this.scanner = scanner;
}

public void iniciar () {
    int opcao;

    do {
        apresentarMenu();
        opcao = lerOpcao();

        switch (opcao) {
            case 1 -> cadastrar();
            case 2 -> System.out.println(controller.listar());
            case 3 -> buscarPorNome();
            case 4 -> atualizar();
            case 5 -> remover();
            case 0 -> System.out.println("Encerrando o sistema... Até logo!");
            default -> System.out.println("Opçao inválida. Tente novamente.");
        }
        System.out.println();

    }   while (opcao != 0);
}

private void apresentarMenu() {
    System.out.println("""
            ============================
                CADASTRO DE CLIENTES
            ============================
            
            1 - Cadastrar clientes
            2 - Listar clientes
            3 - Buscar por nomes
            4 - Atualizar cliente
            5 - Remover cliente
            6 - Organizar por ordem alfabetica
            0 - Sair
            ============================
            """);
    System.out.println("Escolhe uma opção:");
}
private int lerOpcao() {
    String entrada = scanner.nextLine().strip();
    try {
        return Integer.parseInt(entrada);
    } catch (NumberFormatException e) {
        return -1;
    }
}

private void cadastrar() {
    System.out.println("nome: ");
    String nome = scanner.nextLine();

    System.out.println("E-mail: ");
    String email = scanner.nextLine();

    System.out.println("Telefone: ");
    String telefone = scanner.nextLine();

    System.out.println("Cidade: ");
    String cidade = scanner.nextLine();

    System.out.println(controller.cadastrar(nome, email, telefone, cidade));
}

private void buscarPorNome() {
System.out.println("Digite parte do nome: ");
String trecho = scanner.nextLine();
System.out.println(controller.buscarpornome(trecho));
}

private void atualizar() {
System.out.println(controller.listar());
System.out.println("Id do cliente que deseja atualizar: ");
int id = lerOpcao();


    Cliente cliente = controller.buscarPorid(id);
    if (cliente == null) {
        System.out.println("Erro: não existe cliente com o id " + id + ".");



        return;
    }
    System.out.println("Novo nome (" + cliente.getNome() + "): ");
    String nome = scanner.nextLine();

    System.out.println("Novo e-mail (" + cliente.getEmail() + "):");
    String email = scanner.nextLine();

    System.out.println("Novo telefone ( " + cliente.getTelefone() + "):");
    String telefone = scanner.nextLine();

    System.out.println("Nova cidade ( " + cliente.getCidade() + "):");
    String cidade = scanner.nextLine();

    System.out.println(controller.atualizar(id, nome, email, telefone, cidade));
}
private void remover (){
    System.out.println(controller.listar());
    System.out.println("Id do cliente que deseja remover: ");
    int id = lerOpcao();
    System.out.println(controller.remover(id));
}
}
