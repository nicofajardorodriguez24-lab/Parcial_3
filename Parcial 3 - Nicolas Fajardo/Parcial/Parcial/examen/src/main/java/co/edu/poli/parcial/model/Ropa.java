package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase que representa una prenda de ropa dentro del sistema.
 *
 * <p>Hereda de {@link Producto} e implementa {@link Serializable}
 * para permitir la persistencia de los datos en archivos.</p>
 *
 * <p>Incluye un atributo adicional que define la talla de la prenda.</p>
 */
public class Ropa extends Producto {

    /** Talla de la prenda de ropa */
    private String talla;

    /**
     * Constructor por defecto.
     * <p>Permite crear una instancia de {@code Ropa} sin inicializar sus atributos.</p>
     */
    public Ropa() {}

    /**
     * Constructor que inicializa todos los atributos de la prenda de ropa.
     *
     * @param codigo código único del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     * @param proveedor objeto {@link Proveedor} asociado al producto
     * @param talla talla de la prenda de ropa
     */
    public Ropa(String codigo, String nombre, double precio, int stock, Proveedor proveedor, String talla) {
        super(codigo, nombre, precio, stock, proveedor);
        this.talla = talla;
    }

    /**
     * Obtiene la talla de la prenda.
     *
     * @return talla de la ropa
     */
    public String getTalla() {
        return talla;
    }

    /**
     * Asigna una nueva talla.
     *
     * @param talla nueva talla de la prenda
     */
    public void setTalla(String talla) {
        this.talla = talla;
    }

    /**
     * Muestra la información completa de la prenda en consola.
     * <p>Sobrescribe el método {@link Producto#mostrarInformacion()}.</p>
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- Ropa ---");
        System.out.println("Código: " + getCodigo());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: " + getPrecio());
        System.out.println("Stock: " + getStock());
        System.out.println("Proveedor: " + (getProveedor() != null ? getProveedor().getNombre() : "Sin proveedor"));
        System.out.println("Talla: " + talla);
    }
}

