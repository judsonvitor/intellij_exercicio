package CadastroFinal.Arquitetura.app;

import CadastroFinal.Arquitetura.ServiceClientes.ServiceClientes;
import CadastroFinal.Arquitetura.ControllerClientes.ControllerClientes;
import CadastroFinal.Arquitetura.viewClientes.visualizacao;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ServiceClientes service = new ServiceClientes();
        ControllerClientes controller = new ControllerClientes(service);
        visualizacao view = new visualizacao(controller, scanner);
        view.iniciar();
        scanner.close();

    }
}
