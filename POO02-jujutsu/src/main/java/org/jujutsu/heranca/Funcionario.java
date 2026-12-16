package org.jujutsu.heranca;

public class Funcionario extends Pessoa implements Pagamento{
    String cpf;
    double salario;
    String cargo;

    // Aplicando sobrescrita do metodo da superclasse:
    @Override
    public void apresentar() {
        super.apresentar();
        System.out.println("CPF: " + cpf);
        System.out.println("Salário: " + salario);
        System.out.println("Cargo: " + cargo );
    }

    @Override
    public void falar() {
        System.out.println("Solicita permissão para folga.");
    }

    public  void almocar() {

    }
    // Sobrecarga do metodo anterior:
    public  void almocar(String opcao) {

    }

    // Setters para alterar valores:
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /** Implementação do metodo abstrato da interface Pagamento. */
    @Override
    public void pagar() {
        System.out.println("Pagamento via pix.");
    }
}
