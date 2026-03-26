package model;

public class Pessoa { // encapsulamento (proteger - atribuir condições ao seu atributo)
    // Atributos de uma pessoa - não protegidos
    // String nome;
    // String cpf;
    // int idade;
    
    // Atributos de uma pessoa - privado - só podem ser acessado pela classe,
    // Outras classes e métodos não conseguem acessar esses atributos
    private String nome;
    private String cpf;
    private String dataNasc;

    // Métodos públicos
    // Construtor
    public Pessoa(String nome, String cpf, String dataNasc){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
    }
    // criação dos getters and setters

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

    public String getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(String dataNasc) {
        this.dataNasc = dataNasc;
    }
    
}
