import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SportFuentes extends JFrame {
    private JTextField txtNombre, txtApellidos, txtTelefono, txtEdad;
    private JComboBox<String> cbCuota;
    private DefaultTableModel modelo;

    public SportFuentes() {
        setTitle("SportFuentes");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", crearPanelSocios());
        pestanas.addTab("Reservas", new JPanel());
        pestanas.addTab("Gráficas", new JPanel());
        pestanas.addTab("Ocupación", new JPanel());
        add(pestanas);
    }

    private JPanel crearPanelSocios() {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel formulario = new JPanel(new GridLayout(5, 2));
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();
        cbCuota = new JComboBox<String>(new String[]{"Básica", "Completa", "Estudiante"});
        formulario.add(new JLabel("Nombre:")); formulario.add(txtNombre);
        formulario.add(new JLabel("Apellidos:")); formulario.add(txtApellidos);
        formulario.add(new JLabel("Teléfono:")); formulario.add(txtTelefono);
        formulario.add(new JLabel("Edad:")); formulario.add(txtEdad);
        formulario.add(new JLabel("Cuota:")); formulario.add(cbCuota);
        modelo = new DefaultTableModel(new Object[]{"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"}, 0);
        panel.add(formulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        panel.add(new JButton("Dar de alta"), BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SportFuentes ventana = new SportFuentes();
        ventana.setVisible(true);
    }
}