package persistencia;

import modelo.Item;
import servico.Emprestimo;
import servico.ItemJaEmprestadoException;
import servico.Pessoa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.DateTimeException;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaEmprestimos {
    private final Path arquivo;

    public PersistenciaEmprestimos() {
        this("emprestimos.csv");
    }

    public PersistenciaEmprestimos(String caminhoArquivo) {
        this.arquivo = Paths.get(caminhoArquivo);
    }

    public List<Emprestimo> carregar(List<Item> itens, List<Pessoa> pessoas) {
        List<Emprestimo> emprestimos = new ArrayList<>();

        if (!Files.exists(arquivo)) {
            System.out.println("Arquivo " + arquivo + " ainda não existe. Nenhum empréstimo anterior para carregar.");
            return emprestimos;
        }

        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (CsvUtil.comentarioOuVazia(linha)) continue;

                try {
                    List<String> dados = CsvUtil.separar(linha);
                    if (dados.size() != 6) throw new IllegalArgumentException("Esperados 6 campos.");

                    String patrimonio = dados.get(0);
                    String matricula = dados.get(1);
                    LocalDate dataEmprestimo = LocalDate.parse(dados.get(2));
                    LocalDate dataDevolucao = dados.get(4).isEmpty() ? null : LocalDate.parse(dados.get(4));
                    BigDecimal valorGravado = dataDevolucao == null ? null : new BigDecimal(dados.get(5));
                    if (dataDevolucao != null && dataDevolucao.isBefore(dataEmprestimo)) {
                        throw new IllegalArgumentException("A data de devolução é inválida.");
                    }

                    Item item = buscarItem(itens, patrimonio);
                    Pessoa pessoa = buscarPessoa(pessoas, matricula);
                    if (item == null || pessoa == null) {
                        throw new IllegalArgumentException("Item ou pessoa não cadastrado.");
                    }

                    Emprestimo emprestimo = new Emprestimo(item, pessoa, dataEmprestimo);
                    if (dataDevolucao != null) {
                        emprestimo.devolver(dataDevolucao);
                        // O valor gravado é conferido, mas o valor calculado pela regra do item prevalece.
                        if (emprestimo.getValorMulta().compareTo(valorGravado) != 0) {
                            System.out.println("Aviso: multa recalculada difere do valor salvo na linha " + numeroLinha + ".");
                        }
                    }
                    emprestimos.add(emprestimo);
                } catch (ItemJaEmprestadoException | DateTimeException | IllegalArgumentException e) {
                    System.out.println("Linha " + numeroLinha + " de empréstimos ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler empréstimos: " + e.getMessage());
        }
        return emprestimos;
    }

    public void salvar(List<Emprestimo> emprestimos) {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            escritor.write("# patrimonio,matricula,dataEmprestimo,dataPrevistaDevolucao,dataDevolucao,valorMulta");
            escritor.newLine();
            for (Emprestimo emprestimo : emprestimos) {
                String dataDevolucao = emprestimo.getDataDevolucao() == null
                        ? "" : emprestimo.getDataDevolucao().toString();
                escritor.write(CsvUtil.campo(emprestimo.getItem().getPatrimonio()) + ","
                        + CsvUtil.campo(emprestimo.getPessoa().getMatricula()) + ","
                        + emprestimo.getDataEmprestimo() + ","
                        + emprestimo.getDataPrevistaDevolucao() + ","
                        + dataDevolucao + ","
                        + emprestimo.getValorMulta().toPlainString());
                escritor.newLine();
            }
            System.out.println("Empréstimos salvos em " + arquivo + ".");
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar empréstimos em " + arquivo, e);
        }
    }

    private Item buscarItem(List<Item> itens, String patrimonio) {
        for (Item item : itens) {
            if (item.getPatrimonio().equals(patrimonio)) return item;
        }
        return null;
    }

    private Pessoa buscarPessoa(List<Pessoa> pessoas, String matricula) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getMatricula().equals(matricula)) return pessoa;
        }
        return null;
    }
}
