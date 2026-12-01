package servico;

import java.util.List;
import modelo.Item;
import modelo.Pessoa;

public interface RepositorioLaboratorio {
    List<Item> carregarAcervo();
    List<Pessoa> carregarPessoas();
    List<Emprestimo> carregarEmprestimos(List<Item> itens, List<Pessoa> pessoas);
    void salvarAcervo(List<Item> itens);
    void salvarPessoas(List<Pessoa> pessoas);
    void salvarEmprestimos(List<Emprestimo> emprestimos);
}
