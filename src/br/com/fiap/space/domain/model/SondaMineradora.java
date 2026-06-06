package br.com.fiap.space.domain.model;


public class SondaMineradora extends Sonda {
    public SondaMineradora(
            String id,
            Double energia,
            Coordenada coordenadaAtual) {

        super(id, energia, coordenadaAtual);
    }

    @Override
    public void realizarAcaoLocal() {
        System.out.println("Extraindo");
    }
}

