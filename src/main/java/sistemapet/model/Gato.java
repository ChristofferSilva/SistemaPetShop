
package sistemapet.model;

public class Gato extends Animal {

    public Gato(Long id, String nome, int idade, Cliente cliente) {
        super(id, nome, idade, cliente);
    }

    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }
}
