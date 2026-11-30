package persistencia;

import modelo.Item;
import modelo.Notebook;
import modelo.Projetor;
import modelo.KitComponentes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaAcervo {
    private final Path arquivo;

    public PersistenciaAcervo() {
        this("acervo.csv");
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
                if (CsvUtil.comentarioOuVazia(linha)) continue;

                try {
                    List<String> dados = CsvUtil.separar(linha);
                    if (dados.size() != 3) throw new IllegalArgumentException("Esperados 3 campos.");

                    String tipo = dados.get(0);
                    String patrimonio = dados.get(1);
                    String descricao = dados.get(2);
                    if (patrimonio.isEmpty() || descricao.isEmpty()) {
                        throw new IllegalArgumentException("Patrimônio e descrição são obrigatórios.");
                    }

                    Item item = switch (tipo.toLowerCase()) {
                        case "notebook" -> new Notebook();
                        case "projetor" -> new Projetor();
                        case "kit de componentes", "kitcomponentes" -> new KitComponentes();
                        default -> throw new IllegalArgumentException("Tipo desconhecido: " + tipo);
                    };
                    item.setPatrimonio(patrimonio);
                    item.setDescricao(descricao);
                    item.setEmprestado(false);
                    itens.add(item);
                } catch (RuntimeException e) {
                    System.out.println("Linha " + numeroLinha + " do acervo ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o acervo: " + e.getMessage());
        }
        return itens;
    }

    public void salvar(List<Item> itens) {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8)) {
            escritor.write("# Acervo do laboratorio");
            escritor.newLine();
            escritor.write("# tipo,patrimonio,descricao");
            escritor.newLine();
            for (Item item : itens) {
                String tipo = item.getTipo();
                if ("KitComponentes".equalsIgnoreCase(tipo)) tipo = "Kit de componentes";
                escritor.write(CsvUtil.campo(tipo) + ","
                        + CsvUtil.campo(item.getPatrimonio()) + ","
                        + CsvUtil.campo(item.getDescricao()));
                escritor.newLine();
            }
            System.out.println("Acervo salvo em " + arquivo + ".");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o acervo: " + e.getMessage());
        }
    }
}
