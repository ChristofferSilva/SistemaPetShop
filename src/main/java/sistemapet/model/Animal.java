
package sistemapet.model;

public abstract class Animal {

    private Long id;
    private String nome;
    private int idade;
    private Cliente cliente;

    public Animal(Long id, String nome, int idade, Cliente cliente) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public abstract void emitirSom();
}
