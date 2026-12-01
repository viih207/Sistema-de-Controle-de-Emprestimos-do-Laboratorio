package servico;

import modelo.Item;
import modelo.Pessoa;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {

    private Item item;
    private Pessoa pessoa;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;
    private BigDecimal valorMulta;
    private boolean devolvido;

    // Construtor mais curto
    public Emprestimo(Item item, Pessoa pessoa)
            throws ItemJaEmprestadoException {

        this(item, pessoa, LocalDate.now());
    }

    // Construtor completo
    public Emprestimo(Item item, Pessoa pessoa,
                      LocalDate dataEmprestimo)
            throws ItemJaEmprestadoException {

        if (item == null || pessoa == null || dataEmprestimo == null) {
            throw new IllegalArgumentException(
                    "Os dados do empréstimo são obrigatórios."
            );
        }

        if (item.estaEmprestado()) {
            throw new ItemJaEmprestadoException(
                    "Este item já está emprestado!"
            );
        }

        this.item = item;
        this.pessoa = pessoa;
        this.dataEmprestimo = dataEmprestimo;

        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(
                item.getPrazoEmprestimoDias()
        );

        this.valorMulta = BigDecimal.ZERO;
        this.devolvido = false;

        item.setEmprestado(true);
    }

    public Item getItem() {
        return item;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public BigDecimal getValorMulta() {
        return valorMulta;
    }
    public boolean isDevolvido() {
        return devolvido;
    }
    public BigDecimal devolver() {
        return devolver(LocalDate.now());
    }
    public BigDecimal devolver(LocalDate dataDevolucao) {

        if (devolvido) {
            throw new IllegalStateException(
                    "Este empréstimo já foi devolvido."
            );
        }

        if (dataDevolucao == null || dataDevolucao.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException(
                    "A data de devolução é inválida."
            );
        }

        long diasAtraso = Math.max(
                0,
                ChronoUnit.DAYS.between(
                        dataPrevistaDevolucao,
                        dataDevolucao
                )
        );

        this.valorMulta = item.getRegraMulta().calcularMulta(
                (int) diasAtraso
        );
        this.dataDevolucao = dataDevolucao;

        this.devolvido = true;

        item.setEmprestado(false);

        return valorMulta;
    }

    @Override
    public String toString() {

        return "Empréstimo"
                + "\nItem: " + item
                + "\nPessoa: " + pessoa.getNome()
                + "\nData do empréstimo: " + dataEmprestimo
                + "\nPrevisão de devolução: " + dataPrevistaDevolucao
                + "\nDevolvido: " + (devolvido ? "Sim" : "Não")
                + "\nMulta: R$ " + valorMulta;
    }
}