package CadastroFinal.Arquitetura.ControllerClientes;

import CadastroFinal.Arquitetura.ServiceClientes.ServiceClientes;
import CadastroFinal.Arquitetura.clientes.Cliente;

import java.util.List;

public class ControllerClientes {
    private final ServiceClientes service;

    public ControllerClientes(ServiceClientes service) {
        this.service = service;
    }
public String cadastrar(String nome, String email, String telefone, String cidade) {
    if (nome == null || nome.isBlank()) {
        return "Erro: o nome é obrigatório.";
    }
    if (!email.contains("@")) {
        return "Erro: e-mail inválido.";
    }
    Cliente cliente = service.inserir(nome.strip(), email.strip(), telefone.strip(), cidade.strip() );
    return "Cliente cadastrado com sucesso. Id: " + cliente.getId();
}

public String listar() {
    List<Cliente> clientes = service.buscarTodos();

    if (clientes.isEmpty()) {
        return "Nenhum cliente cadastrado.";
    }

    StringBuilder saida = new StringBuilder();
    saida.append("---Clientes cadastrados").append(clientes.size()).append(")---\n");
    for (Cliente cliente : clientes) {
        saida.append(cliente).append("\n");
    }
return saida.toString().strip();
}
public String buscarpornome(String trecho) {
        if (trecho == null || trecho.isBlank()) {
            return "Erro: informe um texto para busca.";
        }
        List<Cliente> encontrados = service.buscarPorNome(trecho.strip());
        if (encontrados.isEmpty()) {
            return "Nenhum cliente encontrado com o nome informado.";

        }

        StringBuilder saida = new StringBuilder("---RESULTADO DA BUSCA---\n");
        for (Cliente cliente : encontrados){
            saida.append(cliente).append("\n");
        }
        return saida.toString().strip();
}

public String atualizar (int id, String nome, String email, String telefone, String cidade) {
        if (service.buscarPorId(id) == null ) {
            return "Erro: não existe cliente com o id " + id + ".";
        }
        if (nome.isBlank()) {
            return "Erro: o nome é obrigatório.";
        }
        service.atualizar(id, nome.strip(), email.strip(), telefone.strip());
        return "Cliente atualizado com sucesso.";

}

public String remover(int id) {
        boolean removido = service.remover(id);
        if (!removido) {
            return "Erro: não existe cliente com o id " + id + ".";

        }
        return "Cliente removido com sucesso.";

}
public Cliente buscarPorid(int id) {
        return service.buscarPorId(id);}

}
