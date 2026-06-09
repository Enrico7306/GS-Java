package br.com.fiap.space.domain.model;
import br.com.fiap.space.domain.repository.Recarregavel;
import br.com.fiap.space.exception.BateriaRuntimeException;

public abstract class Sonda implements Recarregavel {
    protected Double energia;
    protected Coordenada coordenadaAtual;
    protected String id;
    protected Compartimento compartimentoCarga;


    public Sonda(String id, Double energia) {

        this.id = id;
        this.energia = energia;
        this.coordenadaAtual = new Coordenada(0,0) ;
        this.compartimentoCarga = new Compartimento(100);

    }
    public final void executarRotina(Coordenada destino){
        validarStatus();
        mover(destino);
        realizarAcaoLocal();
        enviarRelatorio();
    }
    public void validarStatus(){
        if (energia <= 0){
            throw new RuntimeException("Bateria Esgotada");
        }
    }
    public void enviarRelatorio(){
        CentroDeComando.getInstancia()
                .adicionarRelatorio(
                        getId()
                                + " finalizou a rotina."
                );;
    }

    public Double getEnergia() {
        return energia;
    }
    public void consumEnergia(Double energia){
        if(this.energia < energia){
            throw new BateriaRuntimeException(" Energia Insuficiente.");
        }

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
    public Compartimento getCompartimentoCarga() {
        return compartimentoCarga;
    }
    public abstract String getTipo();
    @Override
    public void conectarBase() {

        mover(new Coordenada(0,0));

        setEnergia(100.0);

        CentroDeComando.getInstancia()
                .adicionarRelatorio(
                        getId() +
                                " retornou para a base."
                );
    }
    @Override
    public void recarregarNoPlaneta(){
        reabastecerEnergia(30.0);
        CentroDeComando.getInstancia()
                .adicionarRelatorio(
                        getId() +
                                " Recarregou no Planeta");

    }
}


