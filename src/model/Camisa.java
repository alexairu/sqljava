package model;

public class Camisa {
    public int id, ano, partidas, vitorias, derrotas, golsPro, golsContra;
    public String nome;

    public Camisa(int id, String nome, int ano, int partidas, int vitorias, int derrotas, int golsPro, int golsContra) {
        this.id = id;
        this.nome = nome;
        this.ano = ano;
        this.partidas = partidas;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.golsPro = golsPro;
        this.golsContra = golsContra;
    }
}