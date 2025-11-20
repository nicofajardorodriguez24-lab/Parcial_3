package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.Producto;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de OperacionCrud.
 * Gestiona la lista interna de ProduccionAudiovisual
 * y delega la persistencia en OperacionArchivo.
 */
public class ImplOperacionCrud implements OperacionCrud {

    private List<Producto> lista;
    private OperacionArchivo archivo;

    public ImplOperacionCrud() {
        lista = new ArrayList<>();
        archivo = new OperacionArchivo();
    }

    // -------------------------
    //  CRUD
    // -------------------------
    @Override
    public void crear(Producto p) {
        lista.add(p);
    }

    @Override
    public boolean modificar(String codigo, Producto nuevo) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                lista.set(i, nuevo);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(String codigo) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null) {
            lista.remove(p);
            return true;
        }
        return false;
    }

    @Override
    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : lista) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) return p;
        }
        return null;
    }

    @Override
    public List<Producto> listarTodos() {
        return lista;
    }

    // -------------------------
    //  SERIALIZACIÓN / ARCHIVO
    // -------------------------
    public void guardarArchivo() {
        archivo.guardarArchivo(lista);
    }

    public void cargarDesdeArchivo() {
        List<Producto> cargado = archivo.cargarArchivo();
        if (cargado != null) {
            lista = cargado;
        } else {
            lista = new ArrayList<>();
        }
    }
}
