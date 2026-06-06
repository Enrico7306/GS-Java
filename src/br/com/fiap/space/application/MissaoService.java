package br.com.fiap.space.application;
import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.domain.repository.MissaoRepository;
import br.com.fiap.space.infrastructure.MissaoRepositoryMemory;
import java.util.Scanner;
import java.time.LocalDateTime;
public class MissaoService {
    Scanner input = new Scanner(System.in);
    private MissaoRepository repository = new MissaoRepositoryMemory();

    public void criarMissao(String nome, String dados, String destino, LocalDateTime horario, LocalDateTime encerramento) {
        Missao missao = new Missao(nome, dados, destino, horario, null);
        repository.salvar(missao);
    }

    public boolean encerrarMissao(String nome) {
        Missao missao = repository.buscarMissao(nome);
        if (missao != null) {

             missao.setEncerramento(LocalDateTime.now());
             return true;

        } else {
        return false;


        }
    }
    public Missao exibirMissao(String nome){
        return repository.buscarMissao(nome);
    }
}
