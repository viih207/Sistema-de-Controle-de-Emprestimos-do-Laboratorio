package persistencia;

import servico.Pessoa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaPessoas {
    private final Path arquivo;

    public PersistenciaPessoas() {
        this("pessoas.csv");
    }

    public PersistenciaPessoas(String caminhoArquivo) {
        this.arquivo = Paths.get(caminhoArquivo);
    }

    public List<Pessoa> carregar() {
        List<Pessoa> pessoas = new ArrayList<>();

        if (!Files.exists(arquivo)) {
            System.out.println("Arquivo " + arquivo + " não encontrado. Lista de pessoas vazia iniciada.");
            return pessoas;
        }

        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (numeroLinha == 1 && linha.startsWith("\uFEFF")) linha = linha.substring(1);
                if (CsvUtil.comentarioOuVazia(linha)) continue;

                try {
                    String[] dados = linha.split(";", -1);
                    if (dados.length != 2) {
                        throw new IllegalArgumentException("Esperados 2 campos separados por ponto e vírgula.");
                    }
                    pessoas.add(new Pessoa(dados[0].trim(), dados[1].trim()));
                } catch (IllegalArgumentException e) {
                    System.out.println("Linha " + numeroLinha + " de pessoas ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler pessoas: " + e.getMessage());
        }
        return pessoas;
    }

    public void salvar(List<Pessoa> pessoas) {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            escritor.write("# Pessoas autorizadas a pegar itens emprestados");
            escritor.newLine();
            escritor.write("# matricula;nome");
            escritor.newLine();
            for (Pessoa pessoa : pessoas) {
                escritor.write(pessoa.getMatricula() + ";" + pessoa.getNome());
                escritor.newLine();
            }
            System.out.println("Pessoas salvas em " + arquivo + ".");
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar pessoas em " + arquivo, e);
        }
    }
}
