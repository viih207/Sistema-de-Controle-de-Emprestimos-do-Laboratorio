package terminal;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import modelo.FabricaItem;
import modelo.Item;
import persistencia.PersistenciaAcervo;
import persistencia.PersistenciaEmprestimos;
import persistencia.PersistenciaPessoas;
import servico.Emprestimo;
import servico.EmprestimoService;
import servico.ItemJaEmprestadoException;
import persistencia.RepositorioArquivos;
import servico.Pessoa;

public class Main {
    private final Scanner entrada;
    private final EmprestimoService servico;

    private Main(Scanner entrada, Path pasta) {
        this.entrada = entrada;
        servico = new EmprestimoService(new RepositorioArquivos(
                new PersistenciaAcervo(pasta.resolve("acervo.csv").toString()),
                new PersistenciaPessoas(pasta.resolve("pessoas.csv").toString()),
                new PersistenciaEmprestimos(pasta.resolve("emprestimos.csv").toString())));
    }

    public static void main(String[] args) {
        if (args.length > 2 || (args.length == 2 && !"--demonstracao".equals(args[1]))) {
            System.err.println("Uso: terminal.Main [pasta-dos-dados] [--demonstracao]");
            System.exit(1);
        }
        try (Scanner entrada = new Scanner(System.in)) {
            Path pasta = Paths.get(args.length == 0 ? "dados" : args[0]).toAbsolutePath().normalize();
            Files.createDirectories(pasta);
            System.out.println("Dados em " + pasta);
            Main terminal = new Main(entrada, pasta);
            if (args.length == 2) {
                terminal.demonstrar();
            } else {
                terminal.executar();
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada.");
        } catch (IOException | UncheckedIOException | IllegalArgumentException | ItemJaEmprestadoException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    private void executar() {
        while (true) {
            System.out.println("\nEmpréstimos do laboratório");
            System.out.println("1. Cadastrar pessoa");
            System.out.println("2. Cadastrar equipamento");
            System.out.println("3. Listar equipamentos");
            System.out.println("4. Listar pessoas");
            System.out.println("5. Registrar empréstimo");
            System.out.println("6. Registrar devolução");
            System.out.println("7. Consultar histórico");
            System.out.println("8. Listar empréstimos em aberto");
            System.out.println("0. Sair");
            try {
                switch (ler("Opção: ")) {
                    case "1": cadastrarPessoa(); break;
                    case "2": cadastrarItem(); break;
                    case "3": listar(servico.listarTodosItens()); break;
                    case "4": listar(servico.listarPessoas()); break;
                    case "5": emprestar(); break;
                    case "6": devolver(); break;
                    case "7":
                        listar(servico.listarEmprestimos());
                        System.out.println("Total de multas: R$ " + servico.somarMultas());
                        break;
                    case "8": listar(servico.listarEmprestimosAbertos()); break;
                    case "0": return;
                    default: System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException | ItemJaEmprestadoException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void cadastrarPessoa() {
        String matricula = ler("Matrícula: ");
        String nome = ler("Nome: ");
        servico.cadastrarPessoa(new Pessoa(matricula, nome));
    }

    private void cadastrarItem() {
        String tipo = ler("Tipo (1 Notebook, 2 Projetor, 3 Kit de componentes): ");
        Item item;
        switch (tipo) {
            case "1": item = FabricaItem.criar("Notebook"); break;
            case "2": item = FabricaItem.criar("Projetor"); break;
            case "3": item = FabricaItem.criar("Kit de componentes"); break;
            default: throw new IllegalArgumentException("Tipo inválido.");
        }
        item.setPatrimonio(ler("Patrimônio: "));
        item.setDescricao(ler("Descrição: "));
        servico.cadastrarItem(item);
    }

    private void emprestar() throws ItemJaEmprestadoException {
        Item item = servico.buscarItem(ler("Patrimônio: "));
        if (item == null) throw new IllegalArgumentException("Equipamento não cadastrado.");
        Pessoa pessoa = servico.buscarPessoa(ler("Matrícula: "));
        if (pessoa == null) throw new IllegalArgumentException("Pessoa não cadastrada.");
        Emprestimo emprestimo = servico.registrarEmprestimo(item, pessoa);
        System.out.println("Devolução prevista para " + emprestimo.getDataPrevistaDevolucao() + ".");
    }

    private void devolver() {
        String patrimonio = ler("Patrimônio: ");
        System.out.println("Devolução registrada. Multa: R$ " + servico.registrarDevolucao(patrimonio));
    }

    private void demonstrar() throws ItemJaEmprestadoException {
        List<Item> disponiveis = servico.listarItensDisponiveis();
        List<Pessoa> cadastro = servico.listarPessoas();
        System.out.println("\n1. Acervo e pessoas carregados");
        for (Item item : servico.listarTodosItens()) {
            System.out.println(item + " | Prazo: " + item.getPrazoEmprestimoDias() + " dias");
        }
        listar(cadastro);
        if (disponiveis.isEmpty() || cadastro.isEmpty()) {
            throw new IllegalArgumentException("A demonstração precisa de um item disponível e uma pessoa cadastrada.");
        }

        Item item = disponiveis.get(0);
        Pessoa pessoa = cadastro.get(0);
        System.out.println("\n2. Registrar empréstimo");
        System.out.println(servico.registrarEmprestimo(item, pessoa));
        System.out.println("\n3. Tentar emprestar o mesmo item");
        try {
            servico.registrarEmprestimo(item, pessoa);
        } catch (ItemJaEmprestadoException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n4. Registrar devolução");
        servico.registrarDevolucao(item.getPatrimonio());
        System.out.println(item);
        System.out.println("Empréstimos em aberto:");
        listar(servico.listarEmprestimosAbertos());
    }

    private String ler(String pergunta) {
        System.out.print(pergunta);
        return entrada.nextLine().trim();
    }

    private void listar(List<?> registros) {
        if (registros.isEmpty()) System.out.println("Nenhum registro.");
        registros.forEach(System.out::println);
    }
}
