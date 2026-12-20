
package sistemapet.repository;

import sistemapet.model.Animal;

import java.util.ArrayList;
import java.util.List;

public class AnimalRepository {

    private List<Animal> animais = new ArrayList<>();

    public void salvar(Animal animal) {
        animais.add(animal);
    }

    public List<Animal> listarTodos() {
        return animais;
    }

    public Animal buscarPorId(Long id) {

        for (Animal animal : animais) {

            if (animal.getId().equals(id)) {
                return animal;
            }
        }

        return null;
    }

    public boolean excluir(Long id) {

        Animal animal = buscarPorId(id);

        if (animal != null) {
            animais.remove(animal);
            return true;
        }

        return false;
    }

    public boolean existeAnimalDoCliente(Long idCliente) {

        for (Animal animal : animais) {

            if (animal.getCliente().getId().equals(idCliente)) {
                return true;
            }
        }

        return false;
    }
}
