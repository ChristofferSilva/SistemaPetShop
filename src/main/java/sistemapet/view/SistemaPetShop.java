
package sistemapet.view;

import sistemapet.model.Cliente;
import sistemapet.model.Animal;
import sistemapet.model.Cachorro;
import sistemapet.model.Gato;

import sistemapet.repository.ClienteRepository;
import sistemapet.repository.AnimalRepository;

import sistemapet.service.ClienteService;
import sistemapet.service.AnimalService;

import java.util.Scanner;

public class SistemaPetShop {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // REPOSITORIES
        ClienteRepository clienteRepository = new ClienteRepository();
        AnimalRepository animalRepository = new AnimalRepository();

        // SERVICES
        AnimalService animalService =
                new AnimalService(animalRepository);

        ClienteService clienteService =
                new ClienteService(clienteRepository, animalService);

        long proximoClienteId = 1;
        long proximoAnimalId = 1;

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== SISTEMA PET SHOP =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Cadastrar animal");
            System.out.println("4 - Listar animais");
            System.out.println("5 - Excluir cliente");
            System.out.println("6 - Excluir animal");
            System.out.println("7 - Editar cliente");
            System.out.println("8 - Editar animal");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");

            try {

                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {

                    case 1:

                        System.out.print("Nome do cliente: ");
                        String nome = entrada.nextLine();

                        System.out.print("Telefone: ");
                        String telefone = entrada.nextLine();

                        System.out.print("Email: ");
                        String email = entrada.nextLine();

                        Cliente cliente = new Cliente(
                                proximoClienteId,
                                nome,
                                telefone,
                                email
                        );

                        clienteService.cadastrar(cliente);

                        proximoClienteId++;

                        System.out.println("Cliente cadastrado com sucesso!");

                        break;

                    case 2:

                        System.out.println("\n===== CLIENTES CADASTRADOS =====");

                        for (Cliente c : clienteService.listarTodos()) {

                            System.out.println("----------------------");
                            System.out.println("ID: " + c.getId());
                            System.out.println("Nome: " + c.getNome());
                            System.out.println("Telefone: " + c.getTelefone());
                            System.out.println("Email: " + c.getEmail());
                        }

                        break;

                    case 3:

                        System.out.print("Nome do animal: ");
                        String nomeAnimal = entrada.nextLine();

                        System.out.print("Idade: ");
                        int idade = Integer.parseInt(entrada.nextLine());

                        System.out.print("ID do tutor: ");
                        Long idTutor = Long.parseLong(entrada.nextLine());

                        Cliente tutor = clienteService.buscarPorId(idTutor);

                        if (tutor == null) {
                            System.out.println("Tutor não encontrado!");
                            break;
                        }

                        System.out.println("1 - Cachorro");
                        System.out.println("2 - Gato");
                        System.out.print("Tipo do animal: ");

                        int tipo = Integer.parseInt(entrada.nextLine());

                        Animal animal;

                        if (tipo == 1) {

                            animal = new Cachorro(
                                    proximoAnimalId,
                                    nomeAnimal,
                                    idade,
                                    tutor
                            );

                        } else if (tipo == 2) {

                            animal = new Gato(
                                    proximoAnimalId,
                                    nomeAnimal,
                                    idade,
                                    tutor
                            );

                        } else {

                            System.out.println("Tipo de animal inválido!");
                            break;
                        }

                        animalService.cadastrar(animal);

                        proximoAnimalId++;

                        System.out.println("Animal cadastrado com sucesso!");

                        break;

                    case 4:

                        System.out.println("\n===== ANIMAIS CADASTRADOS =====");

                        for (Animal a : animalService.listarTodos()) {

                            System.out.println("----------------------");
                            System.out.println("ID: " + a.getId());
                            System.out.println("Nome: " + a.getNome());
                            System.out.println("Idade: " + a.getIdade());
                            System.out.println("Tutor: " + a.getCliente().getNome());

                            a.emitirSom();
                        }

                        break;

                    case 5:

                        System.out.print("Digite o ID do cliente: ");
                        Long idCliente = Long.parseLong(entrada.nextLine());

                        boolean clienteExcluido = clienteService.excluir(idCliente);

                        if (clienteExcluido) {
                            System.out.println("Cliente excluído com sucesso!");
                        } else {
                            System.out.println("Cliente não encontrado!");
                        }

                        break;

                    case 6:

                        System.out.print("Digite o ID do animal: ");
                        Long idAnimal = Long.parseLong(entrada.nextLine());

                        boolean animalExcluido = animalService.excluir(idAnimal);

                        if (animalExcluido) {
                            System.out.println("Animal excluído com sucesso!");
                        } else {
                            System.out.println("Animal não encontrado!");
                        }

                        break;

                    case 7:

                        System.out.print("Digite o ID do cliente: ");
                        Long idEdicao = Long.parseLong(entrada.nextLine());

                        Cliente clienteEditar =
                                clienteService.buscarPorId(idEdicao);

                        if (clienteEditar == null) {
                            System.out.println("Cliente não encontrado!");
                            break;
                        }

                        System.out.print("Novo nome: ");
                        String novoNome = entrada.nextLine();

                        System.out.print("Novo telefone: ");
                        String novoTelefone = entrada.nextLine();

                        System.out.print("Novo email: ");
                        String novoEmail = entrada.nextLine();

                        Cliente clienteAtualizado = new Cliente(
                                idEdicao,
                                novoNome,
                                novoTelefone,
                                novoEmail
                        );

                        if (clienteService.atualizar(clienteAtualizado)) {
                            System.out.println("Cliente atualizado com sucesso!");
                        } else {
                            System.out.println("Não foi possível atualizar!");
                        }

                        break;

                    case 8: {

                        System.out.println("\n===== EDITAR ANIMAL =====");

                        System.out.print("Digite o ID do animal: ");
                        Long idEdicaoAnimal = Long.parseLong(entrada.nextLine());

                        Animal animalEditar =
                                animalService.buscarPorId(idEdicaoAnimal);

                        if (animalEditar == null) {
                            System.out.println("Animal não encontrado!");
                            break;
                        }

                        System.out.println("\nAnimal encontrado!");
                        System.out.println("Nome atual: " + animalEditar.getNome());
                        System.out.println("Idade atual: " + animalEditar.getIdade());

                        System.out.print("Novo nome: ");
                        String novoNomeAnimal = entrada.nextLine();

                        System.out.print("Nova idade: ");
                        int novaIdade = Integer.parseInt(entrada.nextLine());

                        if (novoNomeAnimal.isBlank() || novaIdade < 0) {
                            System.out.println("Dados inválidos!");
                            break;
                        }

                        animalEditar.setNome(novoNomeAnimal);
                        animalEditar.setIdade(novaIdade);

                        System.out.println("\nAnimal atualizado com sucesso!");
                        System.out.println("Novo nome: " + animalEditar.getNome());
                        System.out.println("Nova idade: " + animalEditar.getIdade());

                        break;
                    }

                    case 0:

                        System.out.println("Encerrando o Sistema Pet Shop...");

                        break;

                    default:

                        System.out.println("Opção inválida!");

                }

            } catch (NumberFormatException e) {

                System.out.println("Digite um número válido!");

            } catch (IllegalArgumentException e) {

                System.out.println("Erro: " + e.getMessage());

            }
        }

        entrada.close();
    }
}
