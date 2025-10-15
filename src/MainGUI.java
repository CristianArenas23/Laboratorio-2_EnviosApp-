import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {
    private final GestorEnvios gestor = new GestorEnvios();

    private JTextField tfCodigo;
    private JTextField tfCliente;
    private JTextField tfPeso;
    private JTextField tfDistancia;
    private JComboBox<String> cbTipo;
    private DefaultTableModel tableModel;
    private JTable table;

    public MainGUI() {
        super("Registro de Envios");
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        Font fuente = new Font("Segoe UI", Font.PLAIN, 13);
        Font fuenteNegrita = new Font("Segoe UI", Font.BOLD, 13);

        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 8));
        JButton btnAgregar = new JButton("➕");
        JButton btnEliminar = new JButton("➖");

        btnAgregar.setFont(new Font("Segoe UI Symbol", Font.BOLD, 22));
        btnEliminar.setFont(new Font("Segoe UI Symbol", Font.BOLD, 22));
        btnAgregar.setPreferredSize(new Dimension(70, 50));
        btnEliminar.setPreferredSize(new Dimension(70, 50));

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.NORTH);

        
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 6, 5, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNumero = new JLabel("Número");
        JLabel lblCliente = new JLabel("Cliente");
        JLabel lblTipo = new JLabel("Tipo");
        JLabel lblDistancia = new JLabel("Distancia en Km");
        JLabel lblPeso = new JLabel("Peso");

        lblNumero.setFont(fuenteNegrita);
        lblCliente.setFont(fuenteNegrita);
        lblTipo.setFont(fuenteNegrita);
        lblDistancia.setFont(fuenteNegrita);
        lblPeso.setFont(fuenteNegrita);

        tfCodigo = new JTextField();
        tfCliente = new JTextField();
        tfPeso = new JTextField();
        tfDistancia = new JTextField();
        cbTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});

        tfCodigo.setFont(fuente);
        tfCliente.setFont(fuente);
        tfPeso.setFont(fuente);
        tfDistancia.setFont(fuente);
        cbTipo.setFont(fuente);

        
        Dimension campoTamaño = new Dimension(150, 25);
        tfCodigo.setPreferredSize(campoTamaño);
        tfCliente.setPreferredSize(campoTamaño);
        tfPeso.setPreferredSize(campoTamaño);
        tfDistancia.setPreferredSize(campoTamaño);

        
        c.gridx = 0; c.gridy = 0; panelFormulario.add(lblNumero, c);
        c.gridx = 1; c.gridy = 0; panelFormulario.add(tfCodigo, c);
        c.gridx = 2; c.gridy = 0; panelFormulario.add(lblTipo, c);
        c.gridx = 3; c.gridy = 0; panelFormulario.add(cbTipo, c);

        
        c.gridx = 0; c.gridy = 1; panelFormulario.add(lblCliente, c);
        c.gridx = 1; c.gridy = 1; panelFormulario.add(tfCliente, c);
        c.gridx = 2; c.gridy = 1; panelFormulario.add(lblDistancia, c);
        c.gridx = 3; c.gridy = 1; panelFormulario.add(tfDistancia, c);

        
        c.gridx = 0; c.gridy = 2; panelFormulario.add(lblPeso, c);
        c.gridx = 1; c.gridy = 2; panelFormulario.add(tfPeso, c);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.setFont(fuente);
        btnCancelar.setFont(fuente);

        c.gridx = 2; c.gridy = 2; panelFormulario.add(btnGuardar, c);
        c.gridx = 3; c.gridy = 2; panelFormulario.add(btnCancelar, c);

        add(panelFormulario, BorderLayout.CENTER);

        
        String[] headers = {"Tipo", "Código", "Cliente", "Peso", "Distancia", "Costo"};
        tableModel = new DefaultTableModel(headers, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(fuente);
        table.getTableHeader().setFont(fuenteNegrita);
        table.setRowHeight(22);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 130));
        add(scrollPane, BorderLayout.SOUTH);

        
        btnAgregar.addActionListener(e -> limpiarCampos());
        btnEliminar.addActionListener(this::onEliminar);
        btnGuardar.addActionListener(this::onGuardar);
        btnCancelar.addActionListener(e -> limpiarCampos());
    }

    
    private void onGuardar(ActionEvent e) {
        String codigo = tfCodigo.getText().trim();
        String cliente = tfCliente.getText().trim();
        String pesoStr = tfPeso.getText().trim();
        String distanciaStr = tfDistancia.getText().trim();
        String tipo = (String) cbTipo.getSelectedItem();

        if (codigo.isEmpty() || cliente.isEmpty() || pesoStr.isEmpty() || distanciaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double peso, distancia;
        try {
            peso = Double.parseDouble(pesoStr);
            distancia = Double.parseDouble(distanciaStr);
            if (peso <= 0 || distancia <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Peso y distancia deben ser números positivos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Envio envio = switch (tipo) {
            case "Terrestre" -> new EnvioTerrestre(cliente, codigo, peso, distancia);
            case "Aéreo" -> new EnvioAereo(cliente, codigo, peso, distancia);
            case "Marítimo" -> new EnvioMaritimo(cliente, codigo, peso, distancia);
            default -> throw new IllegalStateException("Tipo no válido");
        };

        if (!gestor.agregarEnvio(envio)) {
            JOptionPane.showMessageDialog(this, "Ya existe un envío con ese número.", "Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        actualizarTabla();
        limpiarCampos();
        JOptionPane.showMessageDialog(this, "Envío guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onEliminar(ActionEvent e) {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese el número del envío a eliminar:");
        if (codigo == null || codigo.isBlank()) return;
        boolean eliminado = gestor.retirarEnvio(codigo.trim());
        if (eliminado) {
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Envío eliminado.", "Correcto", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el envío.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarTabla() {
        tableModel.setRowCount(0);
        for (Envio e : gestor.listarEnvios()) {
            tableModel.addRow(new Object[]{
                e.getClass().getSimpleName().replace("Envio", ""),
                e.getCodigo(),
                e.getCliente(),
                e.getPesoKg(),
                e.getDistanciaKm(),
                e.calcularTarifa()
            });
        }
    }

    private void limpiarCampos() {
        tfCodigo.setText("");
        tfCliente.setText("");
        tfPeso.setText("");
        tfDistancia.setText("");
        cbTipo.setSelectedIndex(0);
        tfCodigo.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new MainGUI().setVisible(true);
        });
    }
}
