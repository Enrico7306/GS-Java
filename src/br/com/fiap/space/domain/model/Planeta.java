package br.com.fiap.space.domain.model;
import java.util.ArrayList;
import java.util.List;
import br.com.fiap.space.domain.model.Sonda;
public class Planeta {
    private String nome;
    private List<Material> materiais = new ArrayList<>();

    public Planeta(String nome){
        this.nome = nome;

    }

    public String getNome() {
        return nome;
    }
    public List<Material> getMateriais() {
        return materiais;
    }

    public void adicionarMaterial(Material material) {
        materiais.add(material);

    }
    public Material buscarMaterial(String nome) {

        for (Material material : materiais) {
            if (material.getNome().equalsIgnoreCase(nome)) {
                return material;
            }
        }

        return null;
    }

}
