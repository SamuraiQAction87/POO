package org.jujutsu.heranca;

public class Main {
    public static void main(String[] args) {
        // Instanciando o objeto 'funcionario01':
        Funcionario funcionario01 = new Funcionario();

        // Settando os valores dos atributos do objeto 'funcionario01':
        funcionario01.setNome("Yacoov");
        funcionario01.setIdade(39);
        funcionario01.setSexo('M');
        funcionario01.setCpf("123.432.234-54");
        funcionario01.setCargo("DevQAOps");
        funcionario01.setSalario(5.000);

        // Chamando o metodo 'apresentar':
        funcionario01.apresentar();
    }
}
