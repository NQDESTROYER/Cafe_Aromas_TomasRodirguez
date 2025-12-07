package org.example.vista;

import org.example.controlador.TipoCafeControlador;
import org.example.modelo.TipoCafeAromas;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent; // Importar ActionEvent para las firmas de métodos
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    //Componentes
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtCantidad;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JTable tablaCafes;
    private DefaultTableModel tableModel;

    //Controlador MVC
    private final TipoCafeControlador controlador;

    public MainFrame() {
        controlador = new TipoCafeControlador();

        setTitle("Cafe Aromas - Gestion de Recetario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initComponents();
        addListeners();
        cargarTabla();

        setVisible(true);
    }

    private void initComponents() {

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 5));
        txtId = new JTextField();
        txtId.setEditable(false);

        txtNombre = new JTextField(20);
        txtCantidad = new JTextField(10);
        txtPrecio = new JTextField(10);

        panelFormulario.add(new JLabel("Nombre/Descripcion:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Cantidad Ingredientes:"));
        panelFormulario.add(txtCantidad);
        panelFormulario.add(new JLabel("Precio de Venta:"));
        panelFormulario.add(txtPrecio);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar Campos");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.setBorder(BorderFactory.createTitledBorder("Gestion de Tipo de Cafe"));
        panelNorte.add(panelFormulario, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);

        String[] columnas = {"ID", "Nombre", "Cant. Ingredientes", "Precio"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCafes = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tablaCafes);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void addListeners() {
        // referencias a los metodos
        btnAgregar.addActionListener(this::agregarRegistro);
        btnActualizar.addActionListener(this::actualizarRegistro);
        btnEliminar.addActionListener(this::eliminarRegistro);
        btnLimpiar.addActionListener(this::limpiarCampos);

        tablaCafes.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int filaSeleccionada = tablaCafes.getSelectedRow();
                if (filaSeleccionada != -1) {
                    txtId.setText(tableModel.getValueAt(filaSeleccionada, 0).toString());
                    txtNombre.setText(tableModel.getValueAt(filaSeleccionada, 1).toString());
                    txtCantidad.setText(tableModel.getValueAt(filaSeleccionada, 2).toString());
                    txtPrecio.setText(tableModel.getValueAt(filaSeleccionada, 3).toString());
                }
            }
        });
    }

    // Métodos de Interfaz

    public void limpiarCampos(ActionEvent e) {
        txtId.setText("");
        txtNombre.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
        tablaCafes.clearSelection();
    }

    public void cargarTabla() {
        tableModel.setRowCount(0);
        List<TipoCafeAromas> listaCafes = controlador.listarCafes();

        for (TipoCafeAromas cafe : listaCafes) {
            tableModel.addRow(new Object[]{
                    cafe.getId(),
                    cafe.getNombre(),
                    cafe.getCantidadIngredientes(),
                    cafe.getPrecio()
            });
        }
    }

    //Métodos de Lógica

    public void agregarRegistro(ActionEvent e) { // <--- FIRMA CORREGIDA (acepta ActionEvent)
        if (controlador.agregarCafe(txtNombre.getText(), txtCantidad.getText(), txtPrecio.getText())) {
            JOptionPane.showMessageDialog(this, "Registro agregado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos(e);
            cargarTabla();
        }
    }

    public void actualizarRegistro(ActionEvent e) {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (controlador.actualizarCafe(id, txtNombre.getText(), txtCantidad.getText(), txtPrecio.getText())) {
                JOptionPane.showMessageDialog(this, "Registro actualizado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos(e);
                cargarTabla();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un registro de la tabla para actualizar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void eliminarRegistro(ActionEvent e) {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (controlador.eliminarCafe(id)) {
                JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos(e);
                cargarTabla();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un registro de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}