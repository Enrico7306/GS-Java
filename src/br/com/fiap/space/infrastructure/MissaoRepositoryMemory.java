package br.com.fiap.space.infrastructure;

import br.com.fiap.space.domain.model.Missao;
import br.com.fiap.space.domain.repository.MissaoRepository;

import java.util.ArrayList;
import java.util.List;

public class MissaoRepositoryMemory implements MissaoRepository {

    private List<Missao> lista = new ArrayList<>();

    @Override
    public void salvar(Missao missao) {
        lista.add(missao);
    }

    @Override
    public List<Missao> listar() {
        return lista;
    }
    @Override
    public Missao buscarMissao(String nome) {

        for(Missao m : lista) {

            if(m.getNome().equalsIgnoreCase(nome)) {
                return m;
            }

        }

        return null;
    }
    @Override
    public Missao exibirMissao(String nome) {

        for(Missao m : lista) {

            if(m.getNome().equalsIgnoreCase(nome)) {
                return m;
            }

        }

        return null;
    }

}