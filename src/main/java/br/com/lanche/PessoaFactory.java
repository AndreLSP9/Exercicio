package br.com.lanche;

import java.util.concurrent.atomic.AtomicInteger;

public class PessoaFactory {
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Pessoa criarPessoa(String nome, int idade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("Idade não pode ser negativa");
        }
        int id = idGenerator.getAndIncrement();
        return new Pessoa(id, nome.trim(), idade);
    }
}
