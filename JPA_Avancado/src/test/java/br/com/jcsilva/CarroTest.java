package br.com.jcsilva;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.After;
import org.junit.Test;

import br.com.jcsilva.dao.AcessorioDao;
import br.com.jcsilva.dao.CarroDao;
import br.com.jcsilva.dao.IAcessorioDao;
import br.com.jcsilva.dao.ICarroDao;
import br.com.jcsilva.dao.IMarcaDao;
import br.com.jcsilva.dao.MarcaDao;
import br.com.jcsilva.domain.Acessorio;
import br.com.jcsilva.domain.Carro;
import br.com.jcsilva.domain.Marca;

public class CarroTest {

    private ICarroDao carroDao;
    private IMarcaDao marcaDao;
    private IAcessorioDao acessorioDao;

    public CarroTest() {
        carroDao = new CarroDao();
        marcaDao = new MarcaDao();
        acessorioDao = new AcessorioDao();
    }

    @After
    public void end() {
        List<Carro> listCarros = carroDao.buscarTodos();
        listCarros.forEach(carro -> carroDao.excluir(carro));

        List<Marca> listMarcas = marcaDao.buscarTodos();
        listMarcas.forEach(marca -> marcaDao.excluir(marca));

        List<Acessorio> listAcessorios = acessorioDao.buscarTodos();
        listAcessorios.forEach(acessorio -> acessorioDao.excluir(acessorio));
    }

    @Test
    public void cadastrar() {
        Marca marca = criarMarca("M001", "Toyota", "Japão");
        Acessorio acessorio = criarAcessorio("A001", "Ar Condicionado", "Climatização");

        Carro carro = new Carro();
        carro.setCodigo("C001");
        carro.setModelo("Corolla");
        carro.setAno(2024);
        carro.setPreco(120000.00);
        carro.setMarca(marca);
        carro.setAcessorio(acessorio);
        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);
        assertNotNull(carro.getId());
        assertNotNull(carro.getMarca());
        assertNotNull(carro.getAcessorio());
    }

    @Test
    public void buscarPorCodigo() {
        Marca marca = criarMarca("M002", "Honda", "Japão");
        Acessorio acessorio = criarAcessorio("A002", "Vidros Elétricos", "Elétrico");

        Carro carro = new Carro();
        carro.setCodigo("C002");
        carro.setModelo("Civic");
        carro.setAno(2024);
        carro.setPreco(135000.00);
        carro.setMarca(marca);
        carro.setAcessorio(acessorio);
        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);

        Carro carroBD = carroDao.buscarPorCodigo("C002");
        assertNotNull(carroBD);
        assertEquals(carro.getId(), carroBD.getId());
        assertEquals("Civic", carroBD.getModelo());
    }

    @Test
    public void buscarPorMarca() {
        Marca marca = criarMarca("M003", "Ford", "EUA");
        Acessorio acessorio = criarAcessorio("A003", "Teto Solar", "Conforto");

        Carro carro = new Carro();
        carro.setCodigo("C003");
        carro.setModelo("Mustang");
        carro.setAno(2024);
        carro.setPreco(350000.00);
        carro.setMarca(marca);
        carro.setAcessorio(acessorio);
        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);

        Carro carroBD = carroDao.buscarPorMarca(marca);
        assertNotNull(carroBD);
        assertEquals(carro.getId(), carroBD.getId());
        assertEquals("Ford", carroBD.getMarca().getNome());
    }

    @Test
    public void buscarPorAcessorio() {
        Marca marca = criarMarca("M004", "Chevrolet", "EUA");
        Acessorio acessorio = criarAcessorio("A004", "Sensor de Ré", "Segurança");

        Carro carro = new Carro();
        carro.setCodigo("C004");
        carro.setModelo("Onix");
        carro.setAno(2024);
        carro.setPreco(75000.00);
        carro.setMarca(marca);
        carro.setAcessorio(acessorio);
        carro = carroDao.cadastrar(carro);

        assertNotNull(carro);

        Carro carroBD = carroDao.buscarPorAcessorio(acessorio);
        assertNotNull(carroBD);
        assertEquals(carro.getId(), carroBD.getId());
        assertEquals("Sensor de Ré", carroBD.getAcessorio().getDescricao());
    }

    @Test
    public void buscarTodos() {
        Marca marca1 = criarMarca("M005", "Volkswagen", "Alemanha");
        Acessorio acessorio1 = criarAcessorio("A005", "Câmera de Ré", "Segurança");

        Carro carro1 = new Carro();
        carro1.setCodigo("C005");
        carro1.setModelo("Polo");
        carro1.setAno(2024);
        carro1.setPreco(85000.00);
        carro1.setMarca(marca1);
        carro1.setAcessorio(acessorio1);
        carroDao.cadastrar(carro1);

        Marca marca2 = criarMarca("M006", "Fiat", "Itália");
        Acessorio acessorio2 = criarAcessorio("A006", "Bancos de Couro", "Conforto");

        Carro carro2 = new Carro();
        carro2.setCodigo("C006");
        carro2.setModelo("Argo");
        carro2.setAno(2024);
        carro2.setPreco(70000.00);
        carro2.setMarca(marca2);
        carro2.setAcessorio(acessorio2);
        carroDao.cadastrar(carro2);

        List<Carro> list = carroDao.buscarTodos();
        assertNotNull(list);
        assertEquals(2, list.size());
    }

    private Marca criarMarca(String codigo, String nome, String paisOrigem) {
        Marca marca = new Marca();
        marca.setCodigo(codigo);
        marca.setNome(nome);
        marca.setPaisOrigem(paisOrigem);
        return marcaDao.cadastrar(marca);
    }

    private Acessorio criarAcessorio(String codigo, String descricao, String tipo) {
        Acessorio acessorio = new Acessorio();
        acessorio.setCodigo(codigo);
        acessorio.setDescricao(descricao);
        acessorio.setTipo(tipo);
        return acessorioDao.cadastrar(acessorio);
    }
}