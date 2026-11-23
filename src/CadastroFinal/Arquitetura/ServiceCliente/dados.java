package ServiceCliente;

import java.util.ArrayList;
import java.util.List;

import clientes.cliente;

public class dados {

    private final List<cliente> clientes = new ArrayList<>();
    private int proximoID = 1;


    private int indiceDe(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                return i;
            }
        }
return -1;
    }
public List<cliente> buscartodos() {
        return new ArrayList<>(clientes);
}

    public cliente buscarpoID(int id) {
        int indice = indiceDe(id);
        if (indice == -1) {
            return null;
        }
        return clientes.get(indice);
    }


    public List<cliente> buscarpornomes(String trecho) {
        List<cliente> encontrados = new ArrayList<>();
        String alvo = trecho.toLowerCase();
        for (cliente cliente : clientes) {
            if (cliente.getNome().toLowerCase().contains(alvo)) {
                encontrados.add(cliente);
            }
        }
        return encontrados;
    }
    public cliente inserir(String nome, String email, String telefone) {
        cliente cliente = new cliente(proximoID, nome, email, telefone);
        clientes.add(cliente);
        proximoID++;
        return cliente;
    }
}
