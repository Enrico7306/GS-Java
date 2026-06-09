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
        double quantidadeextraida = 10.0;
        materialAtual.retirarQuantidade(quantidadeextraida);

    compartimentoCarga.adicionarMaterial(new Material(materialAtual.getNome(),quantidadeextraida));
    CentroDeComando.getInstancia().adicionarRelatorio(getId()
            + "Extraiu" + materialAtual.getNome() +
            "quantidade" + quantidadeextraida +
            "na cordenada" + getCoordenadaAtual()
            + getEnergia());
        consumEnergia(15.0); }
    public String getTipo() {
        return "MINERADORA";
    }
}

