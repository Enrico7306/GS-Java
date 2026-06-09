package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Material;
import br.com.fiap.space.domain.model.Planeta;
import br.com.fiap.space.domain.repository.PlanetaRepository;
import br.com.fiap.space.infrastructure.PlanetaRepositoryMemory;
import br.com.fiap.space.domain.model.Sonda;

public class PlanetaService {
    private PlanetaRepository repository = new PlanetaRepositoryMemory();
    public void criarPlaneta(String nome){
        Planeta planeta = new Planeta(nome);
        repository.salvar(planeta);
    }
    public Planeta buscarPlaneta(String nome){
        return repository.buscarPlaneta(nome);
    }

    public boolean adicionarMaterialAoPlaneta(String nomePlaneta, String nomeMaterial) {

        Planeta planeta = repository.buscarPlaneta(nomePlaneta);

        if (planeta == null) {
            return false;
        }

        planeta.adicionarMaterial(new Material(nomeMaterial));

        return true;
    }

}
