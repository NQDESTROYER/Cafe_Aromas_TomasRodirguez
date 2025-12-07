package org.example.controlador;

import org.example.dao.TipoCafeDAO;
import org.example.modelo.TipoCafeAromas;
import java.util.List;
import javax.swing.JOptionPane;

public class TipoCafeControlador {

    private final TipoCafeDAO dao;

    public TipoCafeControlador() {
        this.dao = new TipoCafeDAO();
    }

    private TipoCafeAromas validarYCrear(int id, String nombre, String cantidad, String precio) throws NumberFormatException {
        if (nombre.trim().isEmpty() || cantidad.trim().isEmpty() || precio.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        int cantIngredientes = Integer.parseInt(cantidad);
        double precioVenta = Double.parseDouble(precio);

        if (cantIngredientes <= 0 || precioVenta <= 0) {
            JOptionPane.showMessageDialog(null, "Cantidad de ingredientes y Precio deben ser valores positivos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        if (id > 0) {
            return new TipoCafeAromas(id, nombre, cantIngredientes, precioVenta);
        } else {
            return new TipoCafeAromas(nombre, cantIngredientes, precioVenta);
        }
    }

    public boolean agregarCafe(String nombre, String cantidad, String precio) {
        try {
            TipoCafeAromas nuevoCafe = validarYCrear(0, nombre, cantidad, precio);
            return nuevoCafe != null && dao.agregar(nuevoCafe);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error de formato: Cantidad y Precio deben ser numeros validos.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean actualizarCafe(int id, String nombre, String cantidad, String precio) {
        if (id <= 0) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar un registro de la tabla para actualizar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            TipoCafeAromas cafeActualizado = validarYCrear(id, nombre, cantidad, precio);
            return cafeActualizado != null && dao.actualizar(cafeActualizado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error de formato: Cantidad y Precio deben ser numeros validos.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean eliminarCafe(int id) {
        if (id <= 0) {
            return false;
        }
        int confirmacion = JOptionPane.showConfirmDialog(null, "¿Esta seguro de que desea eliminar el registro con ID: " + id + "?", "Confirmar Eliminacion", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            return dao.eliminar(id);
        }
        return false;
    }

    public List<TipoCafeAromas> listarCafes() {
        return dao.listarTodos();
    }
}