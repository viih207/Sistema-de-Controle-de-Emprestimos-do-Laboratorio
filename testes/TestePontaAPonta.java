import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import modelo.Item;
import modelo.KitComponentes;
import modelo.Notebook;
import modelo.Projetor;
import persistencia.PersistenciaAcervo;
import persistencia.PersistenciaEmprestimos;
import persistencia.PersistenciaPessoas;
import persistencia.RepositorioArquivos;
import servico.Emprestimo;
import servico.EmprestimoService;
import servico.ItemJaEmprestadoException;
import servico.MultaFixa;
import servico.MultaIsenta;
import servico.MultaProgressiva;
import servico.Pessoa;

public class TestePontaAPonta {
    public static void main(String[] args) throws Exception {
        Path pasta = Paths.get(args[1]);
        PersistenciaAcervo acervo = new PersistenciaAcervo(pasta.resolve("acervo.csv").toString());
        PersistenciaPessoas cadastro = new PersistenciaPessoas(pasta.resolve("pessoas.csv").toString());
        PersistenciaEmprestimos historico =
                new PersistenciaEmprestimos(pasta.resolve("emprestimos.csv").toString());

        switch (args[0]) {
            case "retirar":
                EmprestimoService servico = new EmprestimoService(new RepositorioArquivos(acervo, cadastro, historico));
                Pessoa ana = new Pessoa("001", "Ana, \"do laboratório\"");
                servico.cadastrarPessoa(ana);
                Notebook notebook = new Notebook(new MultaFixa());
                notebook.setPatrimonio("N001");
                notebook.setDescricao("Notebook, 16 GB");
                servico.cadastrarItem(notebook);
                Projetor projetor = new Projetor(new MultaProgressiva());
                projetor.setPatrimonio("P001");
                projetor.setDescricao("Projetor");
                servico.cadastrarItem(projetor);
                KitComponentes kit = new KitComponentes(new MultaIsenta());
                kit.setPatrimonio("K001");
                kit.setDescricao("Kit");
                servico.cadastrarItem(kit);
                Emprestimo retirada = servico.registrarEmprestimo(notebook, ana);
                exigir(!servico.listarItensDisponiveis().contains(notebook), "notebook indisponível");
                exigir(retirada.getDataPrevistaDevolucao().equals(retirada.getDataEmprestimo().plusDays(7)),
                        "prazo de sete dias");
                try {
                    servico.registrarEmprestimo(notebook, ana);
                    throw new AssertionError("Empréstimo duplicado aceito");
                } catch (ItemJaEmprestadoException esperado) {
                    exigir(servico.listarEmprestimosAbertos().size() == 1, "um empréstimo aberto");
                }
                break;
            case "devolver":
            case "conferir":
                List<Item> itens = acervo.carregar();
                List<Pessoa> pessoas = cadastro.carregar();
                exigir(itens.size() == 3 && pessoas.size() == 1, "cadastros restaurados");
                exigir("Notebook, 16 GB".equals(itens.get(0).getDescricao())
                        && "Ana, \"do laboratório\"".equals(pessoas.get(0).getNome()), "texto CSV preservado");
                exigir(itens.get(1).getRegraMulta().calcularMulta(3).compareTo(new BigDecimal("45")) == 0,
                        "regra progressiva preservada");
                exigir(itens.get(2).getRegraMulta().calcularMulta(3).signum() == 0, "isenção preservada");
                EmprestimoService restaurado =
                        new EmprestimoService(new RepositorioArquivos(acervo, cadastro, historico));
                List<Emprestimo> emprestimos = restaurado.listarEmprestimos();
                exigir(emprestimos.size() == 1, "empréstimo restaurado");
                Emprestimo emprestimo = emprestimos.get(0);
                if ("devolver".equals(args[0])) {
                    exigir(!emprestimo.isDevolvido() && emprestimo.getItem().estaEmprestado(),
                            "empréstimo continua aberto após reiniciar");
                    restaurado.registrarDevolucao(emprestimo.getItem().getPatrimonio(),
                            emprestimo.getDataPrevistaDevolucao().plusDays(2));
                }
                exigir(emprestimo.isDevolvido() && !emprestimo.getItem().estaEmprestado(),
                        "devolução concluída e notebook disponível");
                exigir(emprestimo.getValorMulta().compareTo(new BigDecimal("10.00")) == 0,
                        "multa de R$ 10 por dois dias");
                exigir(restaurado.somarMultas().compareTo(new BigDecimal("10.00")) == 0,
                        "total de multas restaurado");
                break;
            default:
                throw new IllegalArgumentException("Etapa desconhecida: " + args[0]);
        }
        System.out.println("OK: " + args[0]);
    }

    private static void exigir(boolean passou, String mensagem) {
        if (!passou) throw new AssertionError(mensagem);
    }
}
