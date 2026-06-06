package br.com.fiap.space.domain.repository;

import br.com.fiap.space.domain.model.Missao;
import java.util.List;
public interface MissaoRepository {
        void salvar(Missao missao);
        List<Missao> listar();
       Missao buscarMissao(String nome);
       Missao exibirMissao(String nome);
}

