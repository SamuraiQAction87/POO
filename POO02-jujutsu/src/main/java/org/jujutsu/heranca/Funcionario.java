package org.jujutsu.heranca;

public class Funcionario extends Pessoa{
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

    public  void almocar() {

    }
    // Sobrecarga do metodo anterior:
    public  void almocar(String opcao) {

    }
}
