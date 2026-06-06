package br.com.fiap.space.domain.repository;
import java.util.List;
import br.com.fiap.space.domain.model.Astronauta;
    public interface AtronautaRepository {
        void salvar (Astronauta astronauta);
        List<Astronauta> listar();
    }

