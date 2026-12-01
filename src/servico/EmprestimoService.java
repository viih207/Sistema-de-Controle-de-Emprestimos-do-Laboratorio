
package servico;

import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.LocalDate;

import modelo.Item;
import modelo.Pessoa;

public class EmprestimoService {

    private final RepositorioLaboratorio repositorio;
    private final ArrayList<Item> itens;
    private final ArrayList<Emprestimo> emprestimos;
    private final ArrayList<Pessoa> pessoas;

    public EmprestimoService(RepositorioLaboratorio repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException(
                    "O repositório não pode ser nulo."
            );
        }
        this.repositorio = repositorio;
        itens = new ArrayList<>(repositorio.carregarAcervo());
        pessoas = new ArrayList<>(repositorio.carregarPessoas());
        emprestimos = new ArrayList<>(repositorio.carregarEmprestimos(itens, pessoas));
    }

    public ArrayList<Emprestimo> listarEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    public ArrayList<Item> listarTodosItens() {
        return new ArrayList<>(itens);

    }

    public ArrayList<Item> listarItensDisponiveis() {

        ArrayList<Item> disponiveis = new ArrayList<>();

        for (Item item : itens) {

            if (!item.estaEmprestado()) {

                disponiveis.add(item);

            }
        }

        return disponiveis;
    }


    public void cadastrarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "O item não pode ser nulo"
            );
        }
        if (item.getPatrimonio() == null || item.getPatrimonio().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O patrimônio não pode ser vazio"
            );
        }
        if (item.getDescricao() == null || item.getDescricao().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A descrição não pode ser vazia"
            );
        }
        if (patrimonioExiste(item.getPatrimonio())) {
            throw new IllegalArgumentException(
                    "Patrimônio já cadastrado!"
            );
        }
        itens.add(item);
        repositorio.salvarAcervo(listarTodosItens());
    }

    public boolean patrimonioExiste(String patrimonio) {
        return buscarItem(patrimonio) != null;
    }

    public Item buscarItem(String patrimonio) {
        for (Item item : itens) {
            if (item.getPatrimonio().equals(patrimonio)) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<Pessoa> listarPessoas() {
        return new ArrayList<>(pessoas);
    }

    public void cadastrarPessoa(Pessoa pessoa) {
        if (pessoa == null) {
            throw new IllegalArgumentException("A pessoa não pode ser nula.");
        }
        if (buscarPessoa(pessoa.getMatricula()) != null) {
            throw new IllegalArgumentException("Matrícula já cadastrada.");
        }
        pessoas.add(pessoa);
        repositorio.salvarPessoas(listarPessoas());
    }

    public Pessoa buscarPessoa(String matricula) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getMatricula().equals(matricula)) {
                return pessoa;
            }
        }
        return null;
    }

    public Emprestimo registrarEmprestimo(Item item, Pessoa pessoa)
            throws ItemJaEmprestadoException {

        if (item == null || pessoa == null) {
            throw new IllegalArgumentException(
                    "O item e a pessoa devem ser informados."
            );
        }

        Item itemCadastrado = buscarItem(item.getPatrimonio());

        if (itemCadastrado == null) {
            throw new IllegalArgumentException(
                    "Item não encontrado no acervo!"
            );
        }
        Pessoa pessoaCadastrada = buscarPessoa(pessoa.getMatricula());

        if (pessoaCadastrada == null) {
            throw new IllegalArgumentException(
                    "Pessoa não encontrada no cadastro"
            );
        }

        Emprestimo emprestimo = new Emprestimo(itemCadastrado, pessoaCadastrada);

        emprestimos.add(emprestimo);
        repositorio.salvarEmprestimos(listarEmprestimos());

        return emprestimo;
    }

    public ArrayList<Emprestimo> listarEmprestimosAbertos() {
        ArrayList<Emprestimo> abertos = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido()) {
                abertos.add(emprestimo);
            }
        }
        return abertos;
    }

    public BigDecimal registrarDevolucao(String patrimonio) {
        return registrarDevolucao(patrimonio, LocalDate.now());
    }

    public BigDecimal registrarDevolucao(String patrimonio, LocalDate data) {
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido() && emprestimo.getItem().getPatrimonio().equals(patrimonio)) {
                BigDecimal multa = emprestimo.devolver(data);
                repositorio.salvarEmprestimos(listarEmprestimos());
                return multa;
            }
        }
        throw new IllegalArgumentException("Nenhum empréstimo aberto para esse patrimônio.");
    }

    public BigDecimal somarMultas() {
        BigDecimal total = BigDecimal.ZERO;
        for (Emprestimo emprestimo : emprestimos) {
            total = total.add(emprestimo.getValorMulta());
        }
        return total;
    }
}
