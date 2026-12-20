
package sistemapet.service;

import sistemapet.model.Cliente;
import sistemapet.repository.ClienteRepository;

import java.util.List;

public class ClienteService {

    private final ClienteRepository repository;
    private final AnimalService animalService;

    public ClienteService(
            ClienteRepository repository,
            AnimalService animalService) {

        this.repository = repository;
        this.animalService = animalService;
    }

    public void cadastrar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido!");
        }

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório!");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Telefone obrigatório!");
        }

        if (cliente.getEmail() == null || cliente.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email obrigatório!");
        }

        repository.salvar(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.listarTodos();
    }

    public Cliente buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    public boolean excluir(Long id) {

        if (animalService.existeAnimalDoCliente(id)) {

            throw new IllegalArgumentException(
                    "Não é possível excluir! Este cliente possui animais cadastrados."
            );
        }

        return repository.excluir(id);
    }

    public boolean atualizar(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido!");
        }

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório!");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Telefone obrigatório!");
        }

        if (cliente.getEmail() == null || cliente.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email obrigatório!");
        }

        return repository.atualizar(cliente);
    }
}
