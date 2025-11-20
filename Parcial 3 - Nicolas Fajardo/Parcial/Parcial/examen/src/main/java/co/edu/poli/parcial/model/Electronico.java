package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa un producto electrónico.
 * 
 * <p>Contiene los datos específicos de un producto electrónico,
 * como su garantía en meses. Implementa la interfaz 
 * {@link Serializable} para permitir su persistencia en archivos.</p>
 * 
 */
public class Electronico extends Producto {

    /** Cantidad de meses de garantía del producto electrónico */
    private int garantiaMeses;

    /**
     * Constructor vacío por defecto.
     * <p>Permite crear un objeto {@code Electronico} sin inicializar sus atributos.</p>
     */
    public Electronico() {}

    /**
     * Constructor que inicializa todos los atributos del producto electrónico.
     * 
     * @param codigo código único del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     * @param proveedor objeto {@link Proveedor} asociado al producto
     * @param garantiaMeses meses de garantía del producto electrónico
     */
    public Electronico(String codigo, String nombre, double precio, int stock, Proveedor proveedor, int garantiaMeses) {
        super(codigo, nombre, precio, stock, proveedor);
        this.garantiaMeses = garantiaMeses;
    }

    /**
     * Obtiene la cantidad de meses de garantía.
     * 
     * @return garantía en meses
     */
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    /**
     * Asigna la cantidad de meses de garantía.
     * 
     * @param garantiaMeses nueva garantía en meses
     */
    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    /**
     * Muestra la información general del producto electrónico.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Código: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: " + getPrecio());
        System.out.println("Stock: " + getStock());
        System.out.println("Proveedor: " + (getProveedor() != null ? getProveedor().getNombre() : "Sin proveedor"));
        System.out.println("Garantía (meses): " + garantiaMeses);
    }
}
