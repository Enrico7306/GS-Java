package br.com.fiap.space.domain.model;
import br.com.fiap.space.domain.model.Material;
import br.com.fiap.space.domain.model.Sonda;
import br.com.fiap.space.exception.CargaException;

import java.util.ArrayList;
import java.util.List;
public class Compartimento {
    private int capacidadeMax;
    private List<Material> materiais = new ArrayList<>();

    public Compartimento(int capacidadeMaxima) {
        this.capacidadeMax = capacidadeMaxima;
    }
    public void adicionarMaterial(Material materialNovo) {
        for (Material m :materiais) {
            if(calcularCargaAtual() + materialNovo.getQuantidade() < capacidadeMax){
                throw new CargaException (" Carga Excedida. ");
            }
            if (m.getNome().equalsIgnoreCase(materialNovo.getNome())) {
                m.enviarQuantidade(materialNovo.getQuantidade());

                return;
            }
        }
            materiais.add(materialNovo);


    }
    public List<Material> getMateriais() {
        return materiais;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMax;
    }
    public Double calcularCargaAtual() {

        Double total = 0.0;

        for(Material material : materiais) {
            total += material.getQuantidade();
        }

        return total;
    }

}


