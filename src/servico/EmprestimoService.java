
package servico;

import java.util.ArrayList;

import modelo.Item;

public class EmprestimoService {

   private ArrayList<Item> itens = new ArrayList<>();
   private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
   private ArrayList<Pessoa> pessoas = new ArrayList<>();

    public ArrayList<Item> listarTodosItens() {
        return new ArrayList<>(itens);

    }
    public ArrayList<Item> listarItensDisponiveis() {

        ArrayList<Item> disponiveis = new ArrayList<>();

            for (Item item : itens) {

                if (!item.estaEmprestado()) {

                    disponiveis.add(item);

        }
    }

    return disponiveis;
}



    public void cadastrarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException(
                    "O item não pode ser nulo"
            );
        }
        if (item.getPatrimonio() == null || item.getPatrimonio().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O patrimônio não pode ser vazio"
            );
        }
        if (item.getDescricao() == null || item.getDescricao().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A descrição não pode ser vazia"
            );
        }
        if (patrimonioExiste(item.getPatrimonio())) {
            throw new IllegalArgumentException(
                    "Patrimônio já cadastrado!"
            );
        }
        itens.add(item);
    }

    public boolean patrimonioExiste(String patrimonio){
        return buscarItem(patrimonio) != null;
    }
    public Item buscarItem(String patrimonio){
        for (Item item : itens){
            if(item.getPatrimonio().equals(patrimonio)){
                return item;
            }
        }
        return null;
    }
    public ArrayList<Pessoa> listarPessoas(){
        return new ArrayList<>(pessoas);
    }
    public Pessoa buscarPessoa(String matricula) {
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getMatricula().equals(matricula)) {
                return pessoa;
            }
        }
        return null;
    }
    public Emprestimo registrarEmprestimo(Item item, Pessoa pessoa)
            throws ItemJaEmprestadoException {

        if (item == null || pessoa == null) {
            throw new IllegalArgumentException(
                    "O item e a pessoa devem ser informados."
            );
        }

        Item itemCadastrado = buscarItem(item.getPatrimonio());

        if (itemCadastrado == null) {
            throw new IllegalArgumentException(
                    "Item não encontrado no acervo!"
            );
        }
        Pessoa pessoaCadastrada = buscarPessoa(pessoa.getMatricula());

        if(pessoaCadastrada == null) {
                throw new IllegalArgumentException(
                        "Pessoa não encontrada no cadastro"
                );
        }

        Emprestimo emprestimo = new Emprestimo(itemCadastrado, pessoaCadastrada);

        emprestimos.add(emprestimo);

        return emprestimo;
    }
    public ArrayList<Emprestimo> listarEmprestimosAbertos(){
        ArrayList<Emprestimo> abertos = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos){
            if(!emprestimo.isDevolvido()){
                abertos.add(emprestimo);
            }
        }
        return abertos;
    }
}