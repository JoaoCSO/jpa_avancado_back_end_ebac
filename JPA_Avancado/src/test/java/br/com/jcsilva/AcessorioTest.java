package br.com.jcsilva;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.After;
import org.junit.Test;

import br.com.jcsilva.dao.AcessorioDao;
import br.com.jcsilva.dao.IAcessorioDao;
import br.com.jcsilva.domain.Acessorio;

public class AcessorioTest {

    private IAcessorioDao acessorioDao;

    public AcessorioTest() {
        acessorioDao = new AcessorioDao();
    }

    @After
    public void end() {
        List<Acessorio> list = acessorioDao.buscarTodos();
        list.forEach(acessorio -> acessorioDao.excluir(acessorio));
    }

    @Test
    public void cadastrar() {
        Acessorio acessorio = new Acessorio();
        acessorio.setCodigo("A001");
        acessorio.setDescricao("Ar Condicionado Digital");
        acessorio.setTipo("Climatização");
        acessorio = acessorioDao.cadastrar(acessorio);

        assertNotNull(acessorio);
        assertNotNull(acessorio.getId());
    }

    @Test
    public void buscarPorCodigo() {
        Acessorio acessorio = new Acessorio();
        acessorio.setCodigo("A002");
        acessorio.setDescricao("Vidros Elétricos");
        acessorio.setTipo("Elétrico");
        acessorio = acessorioDao.cadastrar(acessorio);

        assertNotNull(acessorio);

        Acessorio acessorioBD = acessorioDao.buscarPorCodigo("A002");
        assertNotNull(acessorioBD);
        assertEquals(acessorio.getId(), acessorioBD.getId());
    }

    @Test
    public void buscarTodos() {
        Acessorio acessorio1 = new Acessorio();
        acessorio1.setCodigo("A003");
        acessorio1.setDescricao("Teto Solar");
        acessorio1.setTipo("Conforto");
        acessorioDao.cadastrar(acessorio1);

        Acessorio acessorio2 = new Acessorio();
        acessorio2.setCodigo("A004");
        acessorio2.setDescricao("Sensor de Ré");
        acessorio2.setTipo("Segurança");
        acessorioDao.cadastrar(acessorio2);

        List<Acessorio> list = acessorioDao.buscarTodos();
        assertNotNull(list);
        assertEquals(2, list.size());
    }
}