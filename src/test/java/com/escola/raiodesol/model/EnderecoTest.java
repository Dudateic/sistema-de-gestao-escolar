package com.escola.raiodesol.model;

import com.escola.raiodesol.model.Endereco;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnderecoTest {

    @Test
    void construtorCompletoDeveAtribuirValoresCorretamente() {
        Endereco endereco = new Endereco("Rua A", "Centro", 12345678L, "São Paulo", "SP");

        assertEquals("Rua A", endereco.getRua());
        assertEquals("Centro", endereco.getBairro());
        assertEquals(12345678L, endereco.getCep());
        assertEquals("São Paulo", endereco.getCidade());
        assertEquals("SP", endereco.getEstado());
    }

    @Test
    void construtorPadraoDeveInicializarComValoresDefault() {
        Endereco endereco = new Endereco();

        assertEquals("", endereco.getRua());
        assertEquals("", endereco.getBairro());
        assertEquals(0, endereco.getCep());
        assertEquals("", endereco.getCidade());
        assertEquals("", endereco.getEstado());
    }

    @Test
    void getSetRua() {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua B");

        assertEquals("Rua B", endereco.getRua());
    }

    @Test
    void getSetBairro() {
        Endereco endereco = new Endereco();
        endereco.setBairro("Bela Vista");

        assertEquals("Bela Vista", endereco.getBairro());
    }

    @Test
    void getSetCep() {
        Endereco endereco = new Endereco();
        endereco.setCep(98765432L);

        assertEquals(98765432L, endereco.getCep());
    }

    @Test
    void getSetCidade() {
        Endereco endereco = new Endereco();
        endereco.setCidade("Rio de Janeiro");

        assertEquals("Rio de Janeiro", endereco.getCidade());
    }

    @Test
    void getSetEstado() {
        Endereco endereco = new Endereco();
        endereco.setEstado("RJ");

        assertEquals("RJ", endereco.getEstado());
    }
}
