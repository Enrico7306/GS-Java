package br.com.fiap.space.domain.model;
import br.com.fiap.space.domain.model.CentroDeComando;

public class SondaMineradora extends Sonda {
    private Material materialAtual;
    public SondaMineradora(
            String id,
            Double energia,
            Coordenada coordenadaAtual) {

        super(id, energia);

    }
    public void setMaterialAtual(Material materialAtual) {
        this.materialAtual = materialAtual;
    }

    public Material getMaterialAtual() {
        return materialAtual;
    }

    @Override
    public void realizarAcaoLocal() {
        if (materialAtual == null) {
            throw new RuntimeException("Nenhum material definido para mineração.");
        }
        double quantidadeextraida = 30.0;
        materialAtual.retirarQuantidade(quantidadeextraida);
        consumEnergia(30.0);
    compartimentoCarga.adicionarMaterial(new Material(materialAtual.getNome(),quantidadeextraida));
        CentroDeComando.getInstancia().adicionarRelatorio(
                "Sonda " + getId()
                        + " extraiu " + quantidadeextraida
                        + " de " + materialAtual.getNome()
                        + " na coordenada " + getCoordenadaAtual()
                        + ". Energia atual: " + getEnergia()
        );

    }
    public String getTipo() {
        return "MINERADORA";
    }
}

