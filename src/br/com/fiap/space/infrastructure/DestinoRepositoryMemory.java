package br.com.fiap.space.infrastructure;
import java.util.List;
import java.util.ArrayList;

import br.com.fiap.space.domain.repository.DestinoRepository;
public class DestinoRepositoryMemory implements DestinoRepository {
 private List<Coordenada> lista = new ArrayList<>();

    @Override
    public void salvar(Coordenada destino) {
        lista.add(destino);
    }

    @Override
    public List<Coordenada> listar() {
        return lista;
    }

}
