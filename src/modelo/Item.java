package modelo;

import servico.RegraMulta;

public abstract class Item {
    private String tipo;
    private String patrimonio;
    private String descricao;
    private boolean emprestado;   // novo

    public Item(String tipo) {
        this(tipo,"","",false);
    }

    public Item(String tipo, String patrimonio, String descricao, boolean emprestado) {
        this.tipo = tipo;
        this.patrimonio = patrimonio;
        this.descricao = descricao;
        this.emprestado = emprestado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getPatrimonio(){
        return patrimonio;
    }
    public void setPatrimonio(String patrimonio){
        if (patrimonio == null || patrimonio.trim().isEmpty()){
            throw new IllegalArgumentException(
                    "O patrimônio não pode ser vazio."
            );
        }
        if (patrimonio.matches("(?s).*[;\\r\\n].*")) {
            throw new IllegalArgumentException("Campo inválido para o arquivo de dados: patrimonio.");
        }
        this.patrimonio = patrimonio;
    }
    public String getDescricao(){
        return descricao;
    }
    public void setDescricao(String descricao){
        if(descricao == null || descricao.trim().isEmpty()){
            throw new IllegalArgumentException(
                    "A descrição não pode ser vazia"
            );
        }
        if (descricao.matches("(?s).*[;\\r\\n].*")) {
            throw new IllegalArgumentException("Campo inválido para o arquivo de dados: descricao.");
        }
        this.descricao = descricao;
    }
    public abstract int getPrazoEmprestimo();

    // novo: cada subclasse informa sua regra de multa
    public abstract RegraMulta getRegraMulta();

    // novo: o nome que Emprestimo usa
    public int getPrazoEmprestimoDias() {
        return getPrazoEmprestimo();
    }

    // novo
    public boolean estaEmprestado() {
        return emprestado;
    }
    // novo
    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }
    @Override
    public String toString() {
        return "Tipo: " + tipo + " | Patrimônio: " + patrimonio + " | Descrição: " + descricao + " | Situação: " + (emprestado ? "Emprestado" : "Disponível");
    }
}