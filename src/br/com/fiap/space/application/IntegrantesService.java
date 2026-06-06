package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Astronauta;
import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.infrastructure.IntegrantesRepositoryMemory;
import br.com.fiap.space.domain.repository.AtronautaRepository;
import java.util.List;
public class IntegrantesService {
   private  AtronautaRepository tripulacao = new IntegrantesRepositoryMemory();
    public void criarTripulacao(String nome,String Id,Missao missao){
        tripulacao.salvar(new Astronauta(nome ,Id,missao));
    }

    public List<Astronauta> getTripulacao() {
        return tripulacao.listar() ;
    }
}

