package br.com.jcsilva;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.After;
import org.junit.Test;

import br.com.jcsilva.dao.IMarcaDao;
import br.com.jcsilva.dao.MarcaDao;
import br.com.jcsilva.domain.Marca;

public class MarcaTest {

    private IMarcaDao marcaDao;

    public MarcaTest() {
        marcaDao = new MarcaDao();
    }

    @After
    public void end() {
        List<Marca> list = marcaDao.buscarTodos();
        list.forEach(marca -> marcaDao.excluir(marca));
    }

    @Test
    public void cadastrar() {
        Marca marca = new Marca();
        marca.setCodigo("M001");
        marca.setNome("Toyota");
        marca.setPaisOrigem("Japão");
        marca = marcaDao.cadastrar(marca);

        assertNotNull(marca);
        assertNotNull(marca.getId());
    }

    @Test
    public void buscarPorCodigo() {
        Marca marca = new Marca();
        marca.setCodigo("M002");
        marca.setNome("Honda");
        marca.setPaisOrigem("Japão");
        marca = marcaDao.cadastrar(marca);

        assertNotNull(marca);

        Marca marcaBD = marcaDao.buscarPorCodigo("M002");
        assertNotNull(marcaBD);
        assertEquals(marca.getId(), marcaBD.getId());
    }

    @Test
    public void buscarTodos() {
        Marca marca1 = new Marca();
        marca1.setCodigo("M003");
        marca1.setNome("Ford");
        marca1.setPaisOrigem("EUA");
        marcaDao.cadastrar(marca1);

        Marca marca2 = new Marca();
        marca2.setCodigo("M004");
        marca2.setNome("Chevrolet");
        marca2.setPaisOrigem("EUA");
        marcaDao.cadastrar(marca2);

        List<Marca> list = marcaDao.buscarTodos();
        assertNotNull(list);
        assertEquals(2, list.size());
    }
}