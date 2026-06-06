package br.com.fiap.space.application;
import br.com.fiap.space.domain.repository.DestinoRepository;
import br.com.fiap.space.infrastructure.DestinoRepositoryMemory;

import java.time.LocalDate;

public class DestinoService {

    private DestinoRepository destino = new DestinoRepositoryMemory();

    public void novoDestino(LocalDate chegada, LocalDate saida) {
        destino.salvar(new Coordenada(chegada,saida));


    }

}
