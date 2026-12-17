package CadastroFinal.Arquitetura.ServiceClientes;
import java.util.Comparator;
import CadastroFinal.Arquitetura.clientes.Cliente;
import java.util.ArrayList;
import java.util.List;



public class ServiceClientes {
    private final List<Cliente> clientes = new ArrayList<>();
    private int proximoId = 1;






    public List<Cliente> buscarpornomes () {
        List<Cliente> copia = new ArrayList<>(clientes);
        copia.sort(Comparator.comparing(Cliente::getNome, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }



    private int indiceDe(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }



    public List<Cliente> buscartodosOrdenadosPorNomes() {
        List<Cliente> copia = new ArrayList<>(clientes);
        copia.sort(Comparator.comparing(Cliente::getNome,String.CASE_INSENSITIVE_ORDER ) );
        return copia;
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
public boolean existeemail (String email) {
    if (email == null) {
        return false;
    }
    String alvo = email.strip().toLowerCase();
    for (Cliente cliente : clientes) {
        if (cliente.getEmail() != null && cliente.getEmail().strip().toLowerCase().equals(alvo)) {
            return true;
        }
    }
return false;
    }


    public void Ordenarnomes () {
        ArrayList<Cliente> copia = new ArrayList<>();



    }













    public void atualizar(int id, String strip, String strip1, String strip2) {

    }

    public List<Cliente> buscarTodos() {
        return null;
    }
}

