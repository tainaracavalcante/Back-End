public class Adocao {

    private String nome;
    private int idade;
    private TipoAnimal tipo;
    private String raca;
    private String endereco;
    private String telefone;

    public Adocao(){

    }

    public Adocao(String nome, int idade, TipoAnimal tipo, String raca, String endereco, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        this.raca = raca;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public TipoAnimal getTipo() {
        return tipo;
    }

    public String getRaca() {
        return raca;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }
}