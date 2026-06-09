package br.com.fiap.space.infrastructure;

import br.com.fiap.space.domain.model.Sonda;
import br.com.fiap.space.domain.repository.SondaRepository;

import java.util.ArrayList;
import java.util.List;

public class SondaRepositoryMemory implements SondaRepository {

    private List<Sonda> sondas = new ArrayList<>();

    @Override
    public void salvar(Sonda sonda) {
        sondas.add(sonda);
    }

    @Override
    public Sonda buscarPorId(String id) {
        for (Sonda s : sondas) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }

        return null;
    }

    @Override
    public List<Sonda> listar() {
        return sondas;
    }
}