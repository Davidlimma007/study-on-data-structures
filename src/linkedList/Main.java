package linkedList;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        /*
         * Lista encadeada
         * Estrutura de dados linear composta por nós
         * Cada nó armazena um valor e um ponteiro para o próximo nó
         * Estrutura dinâmica
         * Não permite acesso direto por índice
         * Usa mais memória que um array
         */

        LinkedList<Integer> lista = new LinkedList<>();

        //Adicionar Valores
        lista.add(1);
        lista.add(5);
        lista.add(10);

        System.out.println(lista); //Lista
        System.out.println(lista.size()); //Tamanho da lista
        System.out.println(lista.removeFirst()); // Remove o primeiro elemento e mostra o elemento
        System.out.println(lista.removeLast()); //Remove o último elemento e mostra o elemento
        System.out.println(lista.contains(5)); //Verifica se o elemento existe e retorna um valor Booleano
        System.out.println(lista.isEmpty()); //Verifica se a lista está vazia e retorna um valor Booleano
        lista.clear(); //Limpa a lista
    }
}
