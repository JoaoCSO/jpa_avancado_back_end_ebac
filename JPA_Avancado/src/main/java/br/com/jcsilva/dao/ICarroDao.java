package br.com.jcsilva.dao;

import java.util.List;
import br.com.jcsilva.domain.Carro;
import br.com.jcsilva.domain.Marca;
import br.com.jcsilva.domain.Acessorio;

public interface ICarroDao {

    public Carro cadastrar(Carro carro);

    public void excluir(Carro carro);

    public List<Carro> buscarTodos();

    public Carro buscarPorCodigo(String codigo);

    public Carro buscarPorMarca(Marca marca);

    public Carro buscarPorAcessorio(Acessorio acessorio);
}