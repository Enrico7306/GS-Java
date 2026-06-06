package br.com.fiap.space.domain.repository;
import java.util.List;

public interface DestinoRepository {
        void salvar(Coordenada destino);
        List<Coordenada> listar();


        }

