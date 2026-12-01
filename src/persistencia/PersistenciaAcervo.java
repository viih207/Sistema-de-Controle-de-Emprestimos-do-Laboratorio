package persistencia;

import modelo.FabricaItem;
import modelo.Item;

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

public class PersistenciaAcervo {
    private final Path arquivo;

    public PersistenciaAcervo() {
        this("dados/acervo.csv");
    }

    public PersistenciaAcervo(String caminhoArquivo) {
        this.arquivo = Paths.get(caminhoArquivo);
    }

    public List<Item> carregar() {
        List<Item> itens = new ArrayList<>();

        if (!Files.exists(arquivo)) {
            System.out.println("Arquivo " + arquivo + " não encontrado. Acervo vazio iniciado.");
            return itens;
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
                    if (dados.length != 3) {
                        throw new IllegalArgumentException("Esperados 3 campos separados por ponto e vírgula.");
                    }

                    Item item = FabricaItem.criar(dados[0]);
                    item.setPatrimonio(dados[1].trim());
                    item.setDescricao(dados[2].trim());
                    itens.add(item);
                } catch (IllegalArgumentException e) {
                    System.out.println("Linha " + numeroLinha + " do acervo ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o acervo: " + e.getMessage());
        }
        return itens;
    }

    public void salvar(List<Item> itens) {
        List<String> linhas = new ArrayList<>();
        linhas.add("# Acervo do laboratorio");
        linhas.add("# tipo;patrimonio;descricao");
        for (Item item : itens) {
            String tipo = item.getTipo();
            if ("KitComponentes".equalsIgnoreCase(tipo)) tipo = "Kit de componentes";
            linhas.add(tipo + ";" + item.getPatrimonio() + ";" + item.getDescricao());
        }
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
            System.out.println("Acervo salvo em " + arquivo + ".");
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar o acervo em " + arquivo, e);
        }
    }

}
