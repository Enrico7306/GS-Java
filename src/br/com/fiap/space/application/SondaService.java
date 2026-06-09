package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Coordenada;
import br.com.fiap.space.domain.model.Sonda;
import br.com.fiap.space.infrastructure.SondaRepositoryMemory;
import br.com.fiap.space.domain.repository.SondaRepository;

import java.util.List;

public class SondaService {
    private SondaRepository repository = new SondaRepositoryMemory();

    public void cadastrarSonda(Sonda sonda) {
        repository.salvar(sonda);
    }

    public Sonda buscarPorId(String id) {
        return repository.buscarPorId(id);
    }
    public List<Sonda> listarSondas() {
        return repository.listar();
    }
    public Boolean recarregarSonda(String id) {
        Sonda sonda = repository.buscarPorId(id);
        if(sonda == null){
            return false;

        }
        sonda.reabastecerEnergia(20.0);
        return true;
    }
    public boolean executarRotina(String id, Coordenada destino) {
        Sonda sonda = repository.buscarPorId(id);

        if (sonda == null) {
            return false;
        }

        sonda.executarRotina(destino);
        return true;
    }
}

