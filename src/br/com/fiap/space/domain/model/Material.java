package br.com.fiap.space.domain.model;
import br.com.fiap.space.domain.model.Sonda;
public class Material {

    private String nome;
    private Double quantidade;

    public Material(String nome) {
        this.nome = nome;
        this.quantidade = 0.0;
    }
    public Material(String nome,Double quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public Double getQuantidade() {
        return quantidade;
    }
    public void enviarQuantidade(Double quantidade){
        this.quantidade += quantidade;
    }
    public void retirarQuantidade(Double quantidade){
        this.quantidade -= quantidade;
    }

    public void setQuantidade(Double quantidade) {
        this.quantidade = quantidade;
    }
    @Override
    public String toString() {
        return nome + " (" + quantidade + ")";
    }
}