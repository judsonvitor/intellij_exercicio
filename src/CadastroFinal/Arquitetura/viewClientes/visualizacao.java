package viewClientes;

import ControllerClientes.ControllerClientes;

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
        opcao = lerOpcao;

        switch (opcao) {
            case 1 -> cadastrar();
            case 1 -> System.out.println(controller.listar());
            case 1 -> buscarPorNome();
            case 1 -> atualizar();
            case 1 -> remover();
            case 1 -> System.out.println("Encerrando o sistema... Até logo!");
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
            0 - Sair
            ============================
            """);
    System.out.println("Escolhe uma opção:");
}









}
