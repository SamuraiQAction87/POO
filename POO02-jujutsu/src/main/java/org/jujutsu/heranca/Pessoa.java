package org.jujutsu.heranca;

public abstract class Pessoa {
    private String nome;
    private char sexo;
    private int idade;

    // Construtor padrão:
    // Default constructor:
    public Pessoa() {
        this.nome = "";
        this.sexo = 'M';
        this.idade = 0;
    }

    // Constructor completo:
    public Pessoa(String nome, char sexo, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.idade = idade;
    }

    // Getters & Setters:
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Metodo comum para exibir os valores dos atributos:
    // Common method for displaying attribute values:
    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("Sexo: " + sexo);
        System.out.println("Idade: " + idade);
    }

    // Metodo abstrato:
    public abstract void falar();
}
