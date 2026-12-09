package devqaops;

public class Main {
    public static void main(String[] args) {
        // Instâncias com objetos da classe Pessoa:
        Pessoa p1 = new Pessoa();
        // Setando os nomes de forma manual, já que o construtor não aceita parâmetros:

        p1.setNome("Atom");
        p1.setCpf("098.765.432-12");
        p1.setIdade(31);
        p1.setSexo('M');
        p1.setWhatsapp("12-98765-3423");

        // Passando os valores dos atributos por argumento:
        Pessoa p2 = new Pessoa("Moshé", "000.000.000-00", 32, 'M', "11 - 982324252");

        // Chamando o metodo que apresenta os atributos:
        System.out.println("=================================================");
        System.out.println("Cliente:");
        p1.apresentar();
        System.out.println("=================================================");
        System.out.println("Cliente:");
        p2.apresentar();

    }
}
