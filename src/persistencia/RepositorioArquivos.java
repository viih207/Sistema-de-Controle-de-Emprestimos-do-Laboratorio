package persistencia;

import java.util.List;
import modelo.Item;
import servico.Emprestimo;
import servico.Pessoa;
import servico.RepositorioLaboratorio;

public class RepositorioArquivos implements RepositorioLaboratorio {
    private final PersistenciaAcervo acervo;
    private final PersistenciaPessoas pessoas;
    private final PersistenciaEmprestimos emprestimos;

    public RepositorioArquivos(PersistenciaAcervo acervo, PersistenciaPessoas pessoas,
                               PersistenciaEmprestimos emprestimos) {
        this.acervo = acervo;
        this.pessoas = pessoas;
        this.emprestimos = emprestimos;
    }

    @Override
    public List<Item> carregarAcervo() {
        return acervo.carregar();
    }

    @Override
    public List<Pessoa> carregarPessoas() {
        return pessoas.carregar();
    }

    @Override
    public List<Emprestimo> carregarEmprestimos(List<Item> itens, List<Pessoa> cadastro) {
        return emprestimos.carregar(itens, cadastro);
    }

    @Override
    public void salvarAcervo(List<Item> itens) {
        acervo.salvar(itens);
    }

    @Override
    public void salvarPessoas(List<Pessoa> cadastro) {
        pessoas.salvar(cadastro);
    }

    @Override
    public void salvarEmprestimos(List<Emprestimo> historico) {
        emprestimos.salvar(historico);
    }
}
