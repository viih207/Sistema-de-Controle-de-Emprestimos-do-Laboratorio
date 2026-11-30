package modelo;

import servico.RegraMulta;

public abstract class Item {
    private String tipo;
    private int prazo;
    private double multa;
    private String patrimonio;
    private String descricao;
    private boolean emprestado;   // novo

    public Item(String tipo) {
        this(tipo,0,0.00,"","","");
    }

    public Item(String tipo, int prazo, double multa, String patrimonio, String descricao, boolean emprestado) {
        this.tipo = tipo;
        this.prazo = prazo;
        this.multa = multa;
        this.patrimonio = patrimonio;
        this.descricao = descricao;
        this.emprestado = emprestado;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPrazo() {
        return prazo;
    }

    public double getMulta() {
        return multa;
    }

    public String getPatrimonio(){
        return patrimonio;
    }
    public String getDescricao(){
        return descricao;
    }
    public boolean getemprestado(){
        return emprestado;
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
        return "Tipo: " + tipo + " | Prazo: " + prazo + " dias" + " | Multa: R$ " + multa;
    }

    public void setPatrimonio(String patrimonio) {
    }

    public void setDescricao(String descricao) {
    }
}