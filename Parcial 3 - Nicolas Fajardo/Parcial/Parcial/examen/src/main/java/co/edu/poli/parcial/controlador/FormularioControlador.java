package co.edu.poli.parcial.controlador;

import co.edu.poli.parcial.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.*;
import java.util.ArrayList;
import java.util.Optional;

public class FormularioControlador {

    @FXML private TextField txtCodigo, txtNombre, txtPrecio, txtStock;
    @FXML private TextField txtProveedorNombre, txtProveedorId, txtProveedorPais;
    @FXML private TextField txtTalla, txtGarantia;
    @FXML private ComboBox<String> cmbTipo;

    @FXML private TableView<Producto> tabla;
    @FXML private TableColumn<Producto, String> colCodigo, colNombre, colPrecio, colStock;
    @FXML private TableColumn<Producto, String> colProveedor, colProveedorId, colProveedorPais;
    @FXML private TableColumn<Producto, String> colTipo, colExtra;

    private ObservableList<Producto> lista = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Ropa", "Electrónico");

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPrecio())));
        colStock.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getStock())));

        colProveedor.setCellValueFactory(c -> 
            new SimpleStringProperty(c.getValue().getProveedor() != null ? c.getValue().getProveedor().getNombre() : "Sin proveedor")
        );

        colProveedorId.setCellValueFactory(c -> 
            new SimpleStringProperty(c.getValue().getProveedor() != null ? String.valueOf(c.getValue().getProveedor().getId()) : "")
        );

        colProveedorPais.setCellValueFactory(c -> 
            new SimpleStringProperty(c.getValue().getProveedor() != null ? c.getValue().getProveedor().getPais() : "")
        );

        colTipo.setCellValueFactory(c -> 
            new SimpleStringProperty(c.getValue() instanceof Ropa ? "Ropa" : "Electrónico")
        );

        colExtra.setCellValueFactory(c -> {
            if (c.getValue() instanceof Ropa) return new SimpleStringProperty(((Ropa) c.getValue()).getTalla());
            else if (c.getValue() instanceof Electronico) return new SimpleStringProperty(String.valueOf(((Electronico) c.getValue()).getGarantiaMeses()));
            else return new SimpleStringProperty("");
        });

        tabla.setItems(lista);
    }

    @FXML
    private void accionCrear() {
        try {
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Proveedor prov = new Proveedor(
                    Integer.parseInt(txtProveedorId.getText()),
                    txtProveedorNombre.getText(),
                    txtProveedorPais.getText()
            );

            Producto p;
            if ("Ropa".equals(cmbTipo.getValue())) p = new Ropa(codigo, nombre, precio, stock, prov, txtTalla.getText());
            else p = new Electronico(codigo, nombre, precio, stock, prov, Integer.parseInt(txtGarantia.getText()));

            lista.add(p);
            limpiarCampos();

        } catch (Exception e) {
            mostrarError("Datos inválidos: " + e.getMessage());
        }
    }

    @FXML
    private void accionBuscar() {
        String cod = txtCodigo.getText();
        for (Producto p : lista) {
            if (p.getCodigo().equals(cod)) {
                llenarCampos(p);
                return;
            }
        }
        mostrarInfo("No existe un producto con ese código.");
    }

    private void llenarCampos(Producto p) {
        txtCodigo.setText(p.getCodigo());
        txtNombre.setText(p.getNombre());
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        txtStock.setText(String.valueOf(p.getStock()));

        txtProveedorNombre.setText(p.getProveedor().getNombre());
        txtProveedorId.setText(String.valueOf(p.getProveedor().getId()));
        txtProveedorPais.setText(p.getProveedor().getPais());

        if (p instanceof Ropa) {
            cmbTipo.setValue("Ropa");
            txtTalla.setText(((Ropa) p).getTalla());
            txtGarantia.clear();
        } else {
            cmbTipo.setValue("Electrónico");
            txtGarantia.setText(String.valueOf(((Electronico) p).getGarantiaMeses()));
            txtTalla.clear();
        }
    }

    @FXML
    private void accionListar() {
        tabla.refresh();
    }

    @FXML
private void accionModificar() {
    String cod = txtCodigo.getText();
    for (int i = 0; i < lista.size(); i++) {
        Producto p = lista.get(i);
        if (p.getCodigo().equals(cod)) {

            Proveedor prov = new Proveedor(
                    Integer.parseInt(txtProveedorId.getText()),
                    txtProveedorNombre.getText(),
                    txtProveedorPais.getText()
            );

            Producto nuevo;
            try {
                if ("Ropa".equals(cmbTipo.getValue())) {
                    nuevo = new Ropa(cod, txtNombre.getText(),
                            Double.parseDouble(txtPrecio.getText()),
                            Integer.parseInt(txtStock.getText()),
                            prov,
                            txtTalla.getText());
                } else {
                    nuevo = new Electronico(cod, txtNombre.getText(),
                            Double.parseDouble(txtPrecio.getText()),
                            Integer.parseInt(txtStock.getText()),
                            prov,
                            Integer.parseInt(txtGarantia.getText()));
                }
            } catch (Exception e) {
                mostrarError("Datos inválidos al modificar: " + e.getMessage());
                return;
            }

            lista.set(i, nuevo);
            tabla.refresh();
            limpiarCampos();
            mostrarInfo("Producto modificado correctamente.");
            return;
        }
    }
    mostrarError("No se encontró el producto para modificar.");
}

    @FXML
    private void accionEliminar() {
        String cod = txtCodigo.getText();
        Optional<Producto> encontrado = lista.stream().filter(p -> p.getCodigo().equals(cod)).findFirst();
        encontrado.ifPresentOrElse(p -> lista.remove(p), () -> mostrarError("No existe ese producto."));
    }

    @FXML
private void accionSerializar() {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("productos.dat"))) {
        out.writeObject(new ArrayList<>(lista));
        mostrarInfo("Archivo guardado correctamente.");
    } catch (IOException e) {
        mostrarError("Error guardando archivo: " + e.getMessage());
    }
}

@FXML
private void accionDeserializar() {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("productos.dat"))) {
        lista.setAll((java.util.List<Producto>) in.readObject());
        tabla.refresh();
        mostrarInfo("Archivo cargado correctamente.");
    } catch (Exception e) {
        mostrarError("Error cargando archivo: " + e.getMessage());
    }
}
    private void limpiarCampos() {
        txtCodigo.clear(); txtNombre.clear(); txtPrecio.clear(); txtStock.clear();
        txtProveedorNombre.clear(); txtProveedorId.clear(); txtProveedorPais.clear();
        txtTalla.clear(); txtGarantia.clear(); cmbTipo.setValue(null);
    }

    private void mostrarError(String m) { new Alert(Alert.AlertType.ERROR, m).show(); }
    private void mostrarInfo(String m) { new Alert(Alert.AlertType.INFORMATION, m).show(); }
}
