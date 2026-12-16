package org.jujutsu.heranca;

public class Gestor implements Pagamento{
    @Override
    public void pagar() {
        System.out.println("Pagar no dinheiro.");
    }
}
