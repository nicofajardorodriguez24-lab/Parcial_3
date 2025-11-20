package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa un proveedor dentro del sistema de gestión de productos.
 * Un proveedor contiene información básica como su identificador, nombre y país.
 *
 * <p>Esta clase es utilizada por los productos (Ropa y Electrónico), ya que cada
 * uno debe estar asociado a un proveedor para mantener la trazabilidad de su origen.</p>
 *
 * @author Nicolás Fajardo
 */
public class Proveedor implements Serializable {

    /** Identificador único del proveedor */
    private int id;

    /** Nombre comercial del proveedor */
    private String nombre;

    /** País de origen del proveedor */
    private String pais;

    /**
     * Constructor vacío requerido para procesos de serialización y deserialización.
     */
    public Proveedor() {}

    /**
     * Constructor principal para inicializar completamente un proveedor.
     *
     * @param id     Identificador único del proveedor.
     * @param nombre Nombre comercial del proveedor.
     * @param pais   País de origen del proveedor.
     */
    public Proveedor(int id, String nombre, String pais) {
        this.id = id;               // Se asigna el ID único
        this.nombre = nombre;       // Se asigna el nombre del proveedor
        this.pais = pais;           // Se asigna el país del proveedor
    }

    /**
     * Obtiene el identificador del proveedor.
     *
     * @return ID del proveedor.
     */
    public int getId() {
        return id;
    }

    /**
     * Define el ID del proveedor.
     *
     * @param id Número identificador único.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del proveedor.
     *
     * @return Nombre del proveedor.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del proveedor.
     *
     * @param nombre Nombre comercial.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el país del proveedor.
     *
     * @return País de origen.
     */
    public String getPais() {
        return pais;
    }

    /**
     * Define el país del proveedor.
     *
     * @param pais País de origen del proveedor.
     */
    public void setPais(String pais) {
        this.pais = pais;
    }

    /**
     * Retorna el nombre del proveedor. Este método se utiliza principalmente por JavaFX
     * cuando se necesita mostrar el proveedor como texto (por ejemplo, en tablas o ComboBox).
     *
     * @return Nombre del proveedor.
     */
    @Override
    public String toString() {
        return nombre;
    }
}
