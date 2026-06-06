package br.com.fiap.space.domain.model;

public abstract class Sonda {
    protected Double energia;
    protected Coordenada coordenadaAtual;
    protected String id;

    public Sonda(String id, Double energia,
                 Coordenada coordenadaAtual) {

        this.id = id;
        this.energia = energia;
        this.coordenadaAtual = coordenadaAtual;
    }

    public Double getEnergia() {
        return energia;
    }
    public void consumEnergia(Double energia){
        this.energia -= energia;
    }
    public void reabastecerEnergia(Double energia){
        this.energia += energia;
    }

    public void setEnergia(Double energia) {
        this.energia = energia;
    }
    public void mover(Coordenada destino) {
        this.coordenadaAtual = destino;
        consumEnergia(10.0);
    }
    public abstract void realizarAcaoLocal();
    public String getId() {
        return id;
    }

    public Coordenada getCoordenadaAtual() {
        return coordenadaAtual;
    }

}


