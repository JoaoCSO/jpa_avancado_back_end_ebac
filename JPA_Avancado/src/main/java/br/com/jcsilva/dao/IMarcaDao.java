package br.com.jcsilva.dao;

import java.util.List;
import br.com.jcsilva.domain.Marca;

public interface IMarcaDao {

    public Marca cadastrar(Marca marca);

    public void excluir(Marca marca);

    public List<Marca> buscarTodos();

    public Marca buscarPorCodigo(String codigo);
}