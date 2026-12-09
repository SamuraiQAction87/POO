package devqaops;

public class Pessoa {
    // Atributos:
    private String nome;
    private String cpf;
    private int idade;
    private char sexo;
    private String whatsapp;

    // Construtor default:
    public Pessoa() {
        this.nome = "";
        this.cpf = "";
        this.idade = 0;
        this.sexo = 'm';
        this.whatsapp = "";
    }

    // Construtor canônico (recebe todos os atributos nos parâmetros):
    public Pessoa(String nome, String cpf, int idade, char sexo, String whatsapp) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.sexo = sexo;
        this.whatsapp = whatsapp;
    }

    /** Getters & Setters. */
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    // Metodos comuns:
    /** Apresenta todos os atributos em um único metodo. */
    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("Sexo: " + sexo);
        System.out.println("Whatsapp: " + whatsapp);
    }
}



















