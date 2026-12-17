package CadastroFinal.Arquitetura.ControllerClientes;

import CadastroFinal.Arquitetura.ServiceClientes.ServiceClientes;
import CadastroFinal.Arquitetura.clientes.Cliente;

import java.util.ArrayList;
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
    if (email == null || !email.contains("@")) {
        return "Erro: e-mail inválido.";
    }
    if (service.existeemail(email)) {
        return "Erro: já existe um cliente cadastrado com este e-mail.";
    }
    String tel = telefone == null ? "" : telefone.strip();
    String cid = cidade == null ? "" : cidade.strip();
    Cliente cliente = service.inserir(nome.strip(), email.strip(), tel, cid);
    return "Cliente cadastrado com sucesso. Id: " + cliente.getId();
}


public String listarPornome() {
      List<Cliente> clientes = service.buscartodosOrdenadosPorNomes();
      if (clientes.isEmpty()) {
         return "--- Nenhum cliente cadastrado---";
      }
      StringBuilder saida = new StringBuilder();
      saida.append("--- Cliente ordenado por nome(")
              .append(clientes.size())
              // TODO [revisão de erro] (high) Não está reconhecento a palavra clientes, eu acho que lá atrás eu fiz alguma coisa com nomes diferentes
              .append(")---/n");
      for (Cliente cliente : Cliente) {
saida.append(cliente).append("\n");
      }
      return saida.toString();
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
        }        service.atualizar(id, nome.strip(), email.strip(), telefone.strip());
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
