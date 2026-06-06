package br.com.fiap.space.domain.model;

public class Astronauta {
    private String nome ;
    private String Id;
    private Missao missao;

    public Missao getMissao() {
        return missao;
    }
    public Astronauta(String nome , String Id,Missao missao){
        this.nome = nome ;
        this.Id = Id;
        this.missao = missao;
    }
}
