package CadastroFinal.Arquitetura.ServiceClientes;

import CadastroFinal.Arquitetura.clientes.Cliente;
import java.util.ArrayList;
import java.util.List;



public class ServiceClientes {
    private final List<Cliente> clientes = new ArrayList<>();
    private int proximoId = 1;




    private int indiceDe(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    public List<Cliente> buscarTodos() {
        return new ArrayList<>(clientes);
    }

    public Cliente buscarPorId(int id) {
        int indice = indiceDe(id);

        if (indice == -1) {
            return null;
        }
        return clientes.get(indice);
    }

    public List<Cliente> buscarPorNome(String trecho) {
        List<Cliente> encontrados = new ArrayList<>();
        String alvo = trecho.toLowerCase();

        for (Cliente c : clientes) {
            if (c.getNome().toLowerCase().contains(alvo)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }


    public Cliente inserir(String nome, String email, String telefone, String cidade){
        Cliente cliente = new Cliente(proximoId, nome, email, telefone,cidade);
        clientes.add(cliente);
        proximoId++;
        return cliente;
    }

public boolean atualizar(int id, String nome, String email, String telefone, String cidade){
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            return false;
        }
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setCidae(cidade);
        return true;
}

public boolean remover(int id) {
    int indice = indiceDe(id);
    if (indice == -1) {
        return false;
    }

    clientes.remove(indice);
    return true;
}

public int contar() {
    return clientes.size();
}




}

