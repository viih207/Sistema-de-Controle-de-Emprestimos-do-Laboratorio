package modelo;

import Servico.RegraMulta;

public abstract class Item {
    private String tipo;
    private int prazo;
    private double multa;
    private boolean emprestado;   // novo

    public Item(String tipo) {
        this.tipo = tipo;
    }

    public Item(String tipo, int prazo, double multa) {
        this.tipo = tipo;
        this.prazo = prazo;
        this.multa = multa;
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
}