package br.com.fiap.space.infrastructure;

import br.com.fiap.space.domain.model.Astronauta;
import br.com.fiap.space.domain.repository.AtronautaRepository;

import java.util.ArrayList;
import java.util.List;

public class IntegrantesRepositoryMemory implements AtronautaRepository {

    private List<Astronauta> lista = new ArrayList<>();

    @Override
    public void salvar(Astronauta astronauta) {
        lista.add(astronauta);
    }

    @Override
    public List<Astronauta> listar() {
        return lista;
    }
}