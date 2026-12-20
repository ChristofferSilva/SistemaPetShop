
package sistemapet.model;

public class Cachorro extends Animal {

    public Cachorro(Long id, String nome, int idade, Cliente cliente) {
        super(id, nome, idade, cliente);
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }
}
