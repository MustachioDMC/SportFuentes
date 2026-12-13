import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SportFuentes extends JFrame {
    private ArrayList<String[]> socios = new ArrayList<String[]>();
    private ArrayList<String> reservas = new ArrayList<String>();
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JComboBox<String> cbCuota, cbSocio, cbActividad, cbDia;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JPanel grafica;

    public SportFuentes() {
        setTitle("SportFuentes"); 
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", crearPanelSocios());
        pestanas.addTab("Reservas", crearPanelReservas());
        pestanas.addTab("Gráficas", crearGrafica());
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
        formulario.add(new JLabel("Nombre:")); 
        formulario.add(txtNombre);
        formulario.add(new JLabel("Apellidos:")); 
        formulario.add(txtApellidos);
        formulario.add(new JLabel("Teléfono:")); 
        formulario.add(txtTelefono);
        formulario.add(new JLabel("Edad:")); 
        formulario.add(txtEdad);
        formulario.add(new JLabel("Cuota:")); 
        formulario.add(cbCuota);
        modelo = new DefaultTableModel(new Object[]{"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"}, 0);
        tabla = new JTable(modelo);
        JPanel botones = new JPanel();
        JButton alta = new JButton("Dar de alta"); 
        JButton modificar = new JButton("Modificar");
        JButton eliminar = new JButton("Eliminar");
        botones.add(alta); 
        botones.add(modificar); 
        botones.add(eliminar);
        alta.addActionListener(e -> altaSocio());
        modificar.addActionListener(e -> modificarSocio());
        eliminar.addActionListener(e -> eliminarSocio());
        tabla.getSelectionModel().addListSelectionListener(e -> cargarSeleccion());
        panel.add(formulario, BorderLayout.NORTH); 
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER); 
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }
    
    private JPanel crearPanelReservas() {
        JPanel p = new JPanel(new GridLayout(4, 2, 10, 10));
        cbSocio = new JComboBox<String>();
        cbActividad = new JComboBox<String>(new String[]{"Yoga", "Spinning", "Pilates", "CrossFit"});
        cbDia = new JComboBox<String>(new String[]{"Lunes", "Martes", "Miércoles", "Jueves","Viernes", "Sábado", "Domingo"});
        p.add(new JLabel("Socio:"));
        p.add(cbSocio);
        p.add(new JLabel("Actividad:"));
        p.add(cbActividad);
        p.add(new JLabel("Día:"));
        p.add(cbDia);
        JButton reservar = new JButton("Reservar");
        p.add(new JLabel(""));
        p.add(reservar);
        reservar.addActionListener(e -> hacerReserva());
        return p;
    }
    
    private JPanel crearGrafica() {
        grafica = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int y = 50;
                for (String actividad : new String[]{"Yoga", "Spinning", "Pilates", "CrossFit"}) {
                    int total = 0;
                    for (String r : reservas) {
                        if (r.startsWith(actividad + " -")) {
                            total++;
                        }
                    }
                    g.setColor(Color.BLUE);
                    g.fillRect(130, y - 15, total * 30, 20);
                    g.setColor(Color.BLACK);
                    g.drawString(actividad + " (" + total + ")", 20, y);
                    y += 55;
                }
            }
        };
        return grafica;
    }

    private void altaSocio() {
        if (txtNombre.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty() || txtTelefono.getText().trim().isEmpty() || txtEdad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellena todos los campos."); 
            return;
        }
        String[] socio = {txtNombre.getText(), txtApellidos.getText(), txtTelefono.getText(), txtEdad.getText(), cbCuota.getSelectedItem().toString()};
        socios.add(socio); 
        modelo.addRow(socio); 
        cbSocio.addItem(socio[0] + " " + socio[1]);
        limpiar();
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) { 
        	String[] s = socios.get(fila); txtNombre.setText(s[0]); txtApellidos.setText(s[1]); txtTelefono.setText(s[2]); txtEdad.setText(s[3]); cbCuota.setSelectedItem(s[4]); 
        }
    }
    
    private void modificarSocio() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { 
        	JOptionPane.showMessageDialog(this, "Selecciona un socio."); 
        	return; 
        	}
        String[] s = {txtNombre.getText(), txtApellidos.getText(), txtTelefono.getText(), txtEdad.getText(), cbCuota.getSelectedItem().toString()};
        socios.set(fila, s); 
        modelo.removeRow(fila); 
        modelo.insertRow(fila, s);
    }
    
    private void eliminarSocio() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) { 
        	JOptionPane.showMessageDialog(this, "Selecciona un socio."); 
        	return; 
        }
        socios.remove(fila);
        modelo.removeRow(fila);
        cbSocio.removeItemAt(fila);
        limpiar();
    }
    
    private void hacerReserva() {
        if (cbSocio.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Registra primero un socio.");
            return;
        }
        String res = cbActividad.getSelectedItem() + " - " + cbDia.getSelectedItem();
        reservas.add(res);
        JOptionPane.showMessageDialog(this, "Reserva realizada.");
    }
    
    private void limpiar() { 
    	txtNombre.setText(""); 
    	txtApellidos.setText(""); 
    	txtTelefono.setText(""); 
    	txtEdad.setText(""); 
    }


    public static void main(String[] args) {
    	SportFuentes ventana = new SportFuentes(); 
    	ventana.setVisible(true); 
    }
}