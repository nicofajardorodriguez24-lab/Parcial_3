package co.edu.poli.parcial.servicios;

import co.edu.poli.parcial.model.Producto;
import java.util.List;

public interface OperacionCrud {

    void crear(Producto p);

    Producto buscarPorCodigo(String codigo);

    List<Producto> listarTodos();

    boolean modificar(String codigo, Producto nuevo);

    boolean eliminar(String codigo);
}
