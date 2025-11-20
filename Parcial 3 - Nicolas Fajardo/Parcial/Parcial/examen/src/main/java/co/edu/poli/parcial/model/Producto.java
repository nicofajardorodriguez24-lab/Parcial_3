package co.edu.poli.parcial.model;

import java.io.Serializable;

/**
 * Clase abstracta que representa un producto genérico.
 * 
 * <p>Contiene los atributos y métodos comunes que comparten
 * todos los productos del sistema. 
 * Implementa la interfaz {@link Serializable} para permitir
 * su almacenamiento y recuperación desde archivos.</p>
 * 
 * @author 
 */
public abstract class Producto implements Serializable {

    /** Código único que identifica el producto */
    private String codigo;

    /** Nombre del producto */
    private String nombre;

    /** Precio del producto */
    private double precio;

    /** Cantidad disponible en stock */
    private int stock;

    /** Proveedor asociado al producto */
    private Proveedor proveedor;

    /**
     * Constructor vacío por defecto.
     * Permite crear un producto sin inicializar sus atributos.
     */
    public Producto() {}

    /**
     * Constructor que inicializa todos los atributos del producto.
     * 
     * @param codigo código único del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param stock cantidad disponible
     * @param proveedor objeto {@link Proveedor} asociado al producto
     */
    public Producto(String codigo, String nombre, double precio, int stock, Proveedor proveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.proveedor = proveedor;
    }

    /** @return código del producto */
    public String getCodigo() { return codigo; }

    /** @param codigo nuevo código del producto */
    public void setCodigo(String codigo) { this.codigo = codigo; }

    /** @return nombre del producto */
    public String getNombre() { return nombre; }

    /** @param nombre nuevo nombre del producto */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return precio del producto */
    public double getPrecio() { return precio; }

    /** @param precio nuevo precio del producto */
    public void setPrecio(double precio) { this.precio = precio; }

    /** @return stock disponible del producto */
    public int getStock() { return stock; }

    /** @param stock nuevo stock disponible */
    public void setStock(int stock) { this.stock = stock; }

    /** @return proveedor asociado */
    public Proveedor getProveedor() { return proveedor; }

    /** @param proveedor nuevo proveedor asociado */
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    /**
     * Muestra la información general del producto.
     * 
     * <p>Este método debe ser implementado por las subclases 
     * (por ejemplo, {@code Electronico} o {@code Alimento}).</p>
     */
    public abstract void mostrarInformacion();
}
