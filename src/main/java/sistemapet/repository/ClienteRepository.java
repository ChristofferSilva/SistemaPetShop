
package sistemapet.repository;

import sistemapet.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    private List<Cliente> clientes = new ArrayList<>();

    public void salvar(Cliente cliente) {
        clientes.add(cliente);
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public Cliente buscarPorId(Long id) {

        for (Cliente cliente : clientes) {

            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }

        return null;
    }

    public boolean excluir(Long id) {

        Cliente cliente = buscarPorId(id);

        if (cliente != null) {
            clientes.remove(cliente);
            return true;
        }

        return false;
    }

    public boolean atualizar(Cliente clienteAtualizado) {

        Cliente cliente = buscarPorId(clienteAtualizado.getId());

        if (cliente != null) {

            cliente.setNome(clienteAtualizado.getNome());
            cliente.setTelefone(clienteAtualizado.getTelefone());
            cliente.setEmail(clienteAtualizado.getEmail());

            return true;
        }

        return false;
    }
}
