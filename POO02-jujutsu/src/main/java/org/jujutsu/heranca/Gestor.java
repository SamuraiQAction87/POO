package org.jujutsu.heranca;

public class Gestor extends Pessoa implements Pagamento{
    @Override
    public void pagar() {
        System.out.println("Pagar no dinheiro.");
    }

    @Override
    public void falar() {
        System.out.println("Permissão para folgar.");
    }
}
