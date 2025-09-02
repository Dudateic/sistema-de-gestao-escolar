package com.escola.raiodesol.service;

import com.escola.raiodesol.model.Aluno;
import com.escola.raiodesol.model.Endereco;
import com.escola.raiodesol.model.Responsavel;
import com.escola.raiodesol.service.Validador;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadorTest {

    @Test
    public void testValidarAlunoValido() {
        Endereco endereco = new Endereco("Rua A", "Bairro B", 12345678L, "Cidade C", "SP");
        Aluno aluno = new Aluno("Maria", LocalDate.of(2010, 5, 10), 12345678901L, "Cidade Nascimento", 99999999999L, endereco, null);

        assertDoesNotThrow(() -> Validador.validarAluno(aluno));
    }

    @Test
    public void testAlunoNomeInvalido() {
        Aluno aluno = new Aluno("A", LocalDate.of(2010, 5, 10), 12345678901L, "Cidade Nascimento", 99999999999L, null, null);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validador.validarAluno(aluno));
        assertEquals("Nome do aluno deve ter entre 3 e 999 caracteres", ex.getMessage());
    }

    @Test
    public void testAlunoCpfInvalido() {
        Aluno aluno = new Aluno("Maria", LocalDate.of(2010, 5, 10), 123L, "Cidade Nascimento", 99999999999L, null, null);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validador.validarAluno(aluno));
        assertEquals("CPF do aluno inválido (11 dígitos obrigatórios)", ex.getMessage());
    }

    @Test
    public void testValidarResponsavelValido() {
        Endereco endereco = new Endereco("Rua X", "Bairro Y", 87654321L, "Cidade Z", "RJ");
        Responsavel responsavel = new Responsavel(null, 11999998888L, "João", LocalDate.of(1980, 1, 20), endereco, 98765432100L);

        assertDoesNotThrow(() -> Validador.validarResponsavel(responsavel));
    }

    @Test
    public void testResponsavelTelefoneInvalido() {
        Responsavel responsavel = new Responsavel(null, 12345L, "João", LocalDate.of(1980, 1, 20), null, 98765432100L);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validador.validarResponsavel(responsavel));
        assertEquals("Telefone inválido (10 ou 11 dígitos)", ex.getMessage());
    }

    @Test
    public void testResponsavelCpfInvalido() {
        Responsavel responsavel = new Responsavel(null, 11999998888L, "João", LocalDate.of(1980, 1, 20), null, 123L);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validador.validarResponsavel(responsavel));
        assertEquals("CPF do responsável inválido", ex.getMessage());
    }
}
