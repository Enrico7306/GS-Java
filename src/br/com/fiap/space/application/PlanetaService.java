package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Material;
import br.com.fiap.space.domain.model.Planeta;
import br.com.fiap.space.domain.repository.PlanetaRepository;
import br.com.fiap.space.infrastructure.PlanetaRepositoryMemory;
import br.com.fiap.space.domain.model.Sonda;

public class PlanetaService {
    private PlanetaRepository repository = new PlanetaRepositoryMemory();
    public void criarPlaneta(String nome, Material materiais){
        Planeta planeta = new Planeta(nome);
        repository.salvar(planeta);
    }
    public boolean buscarPlaneta(String nome,Sonda sonda){
    Planeta planeta = repository.buscarPlaneta(nome);
    sonda.consumEnergia(30.0);
    if(planeta != null){
        return true;
    }
    else return false;
    }
    public void enviar(Material material ,Double quantidade,Sonda sonda){
        material.enviarQuantidade(quantidade);
        sonda.consumEnergia(30.0);

    }
    public void retirar(Material material , Double quantidade,Sonda sonda){
        material.retirarQuantidade(quantidade);
        sonda.consumEnergia(30.0);
    }

}
