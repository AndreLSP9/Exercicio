package br.com.lanche;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PessoaFactory pessoaFactory = new PessoaFactory();

        // Criação em lote usando List.of
        List<Pessoa> pessoas = List.of(
                pessoaFactory.criarPessoa("Jefté", 34),
                pessoaFactory.criarPessoa("Maria", 28),
                pessoaFactory.criarPessoa("Carlos", 45),
                pessoaFactory.criarPessoa("Ana", 19)
        );

        // Impressão elegante com forEach e lambda
        pessoas.forEach(System.out::println);
    }
}
