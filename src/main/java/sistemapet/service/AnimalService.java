
package sistemapet.service;

import sistemapet.model.Animal;
import sistemapet.repository.AnimalRepository;

import java.util.List;

public class AnimalService {

    private final AnimalRepository repository;

    public AnimalService(AnimalRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Animal animal) {

        if (animal == null) {
            throw new IllegalArgumentException("Animal inválido!");
        }

        if (animal.getNome() == null || animal.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do animal obrigatório!");
        }

        if (animal.getIdade() < 0) {
            throw new IllegalArgumentException("Idade inválida!");
        }

        if (animal.getCliente() == null) {
            throw new IllegalArgumentException("O animal precisa ter um tutor!");
        }

        repository.salvar(animal);
    }

    public List<Animal> listarTodos() {
        return repository.listarTodos();
    }

    public Animal buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    public boolean excluir(Long id) {
        return repository.excluir(id);
    }

    public boolean existeAnimalDoCliente(Long idCliente) {
        return repository.existeAnimalDoCliente(idCliente);
    }
}
