package model;

import utils.Constante;

public class Pet {
    private String nomeCompleto;
    private SexoPet sexo;
    private TipoPet tipo;
    private Endereco endereco;
    private double idade;
    private double peso;
    private String raca;

    public Pet(String nome, SexoPet sexo, TipoPet tipo, Endereco endereco, double idade, double peso, String raca) {
        this.nomeCompleto = nome;
        this.sexo = sexo;
        this.tipo = tipo;
        this.endereco = endereco;
        this.idade = idade;
        this.peso = peso;
        this.raca = raca;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public SexoPet getSexo() {
        return sexo;
    }

    public TipoPet getTipo() {
        return tipo;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public double getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public String getRaca() {
        return raca;
    }

    @Override
    public String toString() {
        return "\n=== DADOS DO PET ===" +
                "\nNome: " + nomeCompleto +
                "\nTipo: " + tipo +
                "\nSexo: " + sexo +
                "\nEndereço: " + endereco +
                "\nIdade: " + (idade == 0 ? Constante.NAO_INFORMADO : idade + " anos") +
                "\nPeso: " + (peso == 0 ? Constante.NAO_INFORMADO : peso + " kg") +
                "\nRaça: " + raca;
    }
}
