package CadastroFinal.Arquitetura.clientes;

public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String cidade;

    public Cliente(int id, String nome, String email, String telefone, String cidade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;

    }


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCidade()
    {
        return cidade;
    }

    public void setCidae(String cidade) {
        this.cidade = cidade;
}




    public String toString() {
        return String.format("[%d] %-20s %-25s %-15s %s", id, nome, email,telefone,cidade);
    }

}
