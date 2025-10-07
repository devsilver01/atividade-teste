package com.example.demo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaBancariaTest {

    @Test
    void deveDepositarValorPositivoCorretamente() {

        ContaBancaria conta = new ContaBancaria("Maria Silva", 100.0);
        double saldoEsperado = 150.0;

        conta.depositar(50.0);


        assertEquals(saldoEsperado, conta.getSaldo(), "O saldo após o depósito deve ser 150.0");
    }

    @Test
    void deveSacarValorComSaldoSuficiente() {

        ContaBancaria conta = new ContaBancaria("João Souza", 200.0);
        double saldoEsperado = 120.0;

        conta.sacar(80.0);

        assertEquals(saldoEsperado, conta.getSaldo(), "O saldo após o saque deve ser 120.0");
    }

    @Test
    void deveLancarExcecaoAoSacarComSaldoInsuficiente() {

        ContaBancaria conta = new ContaBancaria("Ana Costa", 50.0);


        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(100.0);
        });
        

        assertEquals("Saldo insuficiente para realizar o saque.", excecao.getMessage());
    }

    @Test
    void deveLancarExcecaoAoDepositarValorNegativo() {

        ContaBancaria conta = new ContaBancaria("Carlos Pereira", 300.0);


        assertThrows(IllegalArgumentException.class, () -> {
            conta.depositar(-50.0);
        });
    }

    @Test
    void deveLancarExcecaoAoCriarContaComSaldoInicialNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ContaBancaria("Usuario Teste", -100.0);
        });
    }
}