package br.com.jcsilva.dao;

import java.util.List;
import br.com.jcsilva.domain.Acessorio;

public interface IAcessorioDao {

    public Acessorio cadastrar(Acessorio acessorio);

    public void excluir(Acessorio acessorio);

    public List<Acessorio> buscarTodos();

    public Acessorio buscarPorCodigo(String codigo);
}
