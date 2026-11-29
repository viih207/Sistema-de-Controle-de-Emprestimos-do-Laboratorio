
package servico;

import java.util.ArrayList;

import modelo.Item;
import modelo.Notebook;
import modelo.Projetor;
import modelo.KitComponentes;

public class EmprestimoService {

    ArrayList<Item> itens = new ArrayList<>();
    ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void testeLista() {
        itens.add(new Notebook());
        itens.add(new Projetor());
        itens.add(new KitComponentes());

        System.out.println(itens.size());

        for (int i = 0; i < itens.size(); i++) {
            System.out.println(itens.get(i).getPrazoEmprestimo());
        }
    }


    public void listarTodosItens() {

        for (int i = 0; i < itens.size(); i++) {

            System.out.println(itens.get(i));

        }

    }


    public void listarItensDisponiveis() {

        for (int i = 0; i < itens.size(); i++) {

            if (!itens.get(i).estaEmprestado()) {
                System.out.println(itens.get(i));
            }

        }

    }



    public void cadastrarItem(Item item) {
        if (patrimonioExiste(item.getPatrimonio())) {
            System.out.println("Patrimônio já cadastrado!");
        } else {
            itens.add(item);
            System.out.println("Item cadastrado com sucesso!");
        }
    }

    public boolean patrimonioExiste(String patrimonio) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getPatrimonio().equals(patrimonio)) {
                return true;
            }
        }
        return false;
    }

    public Item buscarItem(String patrimonio) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getPatrimonio().equals(patrimonio)) {
                return itens.get(i);
            }
        }
        return null;
    }


    public void registrarEmprestimo(Item item, Pessoa pessoa)
            throws ItemJaEmprestadoException {

        Item itemCadastrado = buscarItem(item.getPatrimonio());

        if (itemCadastrado == null) {
            System.out.println("Item não encontrado no acervo!");
            return;
        }

        Emprestimo emprestimo = new Emprestimo(itemCadastrado, pessoa);

        emprestimos.add(emprestimo);

        System.out.println("Empréstimo registrado com sucesso!");
    }

}
