import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SportFuentes extends JFrame {
    private ArrayList<Socio> socios = new ArrayList<Socio>();
    private ArrayList<Actividad> actividades = new ArrayList<Actividad>();
    private ArrayList<Reserva> reservas = new ArrayList<Reserva>();
    private JTextField txtNombre, txtApellidos, txtTelefono, txtEdad;
    private JComboBox<String> cbCuota;
    private JComboBox<Socio> cbSocio;
    private JComboBox<Actividad> cbActividad;
    private JComboBox<String> cbDia;
    private JSpinner spPlazas;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JPanel grafica;
    private JComboBox<Actividad> cbActividadOcupacion;
    private BarraOcupacion barraOcupacion;

    public SportFuentes() {
        setTitle("SportFuentes");
        setSize(1050, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        cargarActividades();
        JMenuBar barraMenu = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> System.exit(0));
        menu.add(salir);
        barraMenu.add(menu);
        setJMenuBar(barraMenu);
        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", crearSocios());
        pestanas.addTab("Reservas", crearReservas());
        pestanas.addTab("Gráficas", crearGrafica());
        pestanas.addTab("Ocupación", crearOcupacion());
        add(pestanas);
        actualizarCombos();
    }

    private void cargarActividades() {
        actividades.add(new Actividad("Yoga", 15));
        actividades.add(new Actividad("Spinning", 20));
        actividades.add(new Actividad("Pilates", 12));
        actividades.add(new Actividad("CrossFit", 10));
    }

    private JPanel crearSocios() {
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
        JButton alta = new JButton("Dar de alta");
        JButton modificar = new JButton("Modificar");
        JButton eliminar = new JButton("Eliminar");
        JButton limpiar = new JButton("Limpiar");
        JPanel botones = new JPanel();
        botones.add(alta);
        botones.add(modificar);
        botones.add(eliminar);
        botones.add(limpiar);
        alta.addActionListener(e -> altaSocio());
        modificar.addActionListener(e -> modificarSocio());
        eliminar.addActionListener(e -> eliminarSocio());
        limpiar.addActionListener(e -> limpiar());
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccion();
            }
        });

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);

        return panel;
    }

    private void altaSocio() {

        if (txtNombre.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty() || txtTelefono.getText().trim().isEmpty() || txtEdad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellena todos los campos.");
            return;
        }

        int edad;

        try {
            edad = Integer.parseInt(txtEdad.getText().trim());

            if (edad <= 0) {
                JOptionPane.showMessageDialog(this, "La edad debe ser mayor que 0.");
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número.");
            return;
        }

        for (Socio socio : socios) {
            if (socio.telefono.equals(txtTelefono.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Ese teléfono ya está registrado.");
                return;
            }
        }

        Socio socio = new Socio(
            txtNombre.getText().trim(),
            txtApellidos.getText().trim(),
            txtTelefono.getText().trim(),
            edad,
            cbCuota.getSelectedItem().toString()
        );

        socios.add(socio);
        actualizarTablaSocios();
        actualizarCombos();
        limpiar();
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();

        if (fila >= 0) {
            Socio socio = socios.get(fila);
            txtNombre.setText(socio.nombre);
            txtApellidos.setText(socio.apellidos);
            txtTelefono.setText(socio.telefono);
            txtEdad.setText(String.valueOf(socio.edad));
            cbCuota.setSelectedItem(socio.cuota);
        }
    }

    private void modificarSocio() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un socio.");
            return;
        }

        if (txtNombre.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty() || txtTelefono.getText().trim().isEmpty() || txtEdad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellena todos los campos.");
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(txtEdad.getText().trim());

            if (edad <= 0) {
                JOptionPane.showMessageDialog(this, "La edad debe ser mayor que 0.");
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número.");
            return;
        }

        for (int i = 0; i < socios.size(); i++) {
            if (i != fila && socios.get(i).telefono.equals(txtTelefono.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Ese teléfono ya pertenece a otro socio.");
                return;
            }
        }

        Socio socio = socios.get(fila);
        socio.nombre = txtNombre.getText().trim();
        socio.apellidos = txtApellidos.getText().trim();
        socio.telefono = txtTelefono.getText().trim();
        socio.edad = edad;
        socio.cuota = cbCuota.getSelectedItem().toString();

        actualizarTablaSocios();
        actualizarCombos();
    }

    private void eliminarSocio() {
        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un socio.");
            return;
        }

        Socio socio = socios.get(fila);
        socios.remove(fila);

        for (int i = reservas.size() - 1; i >= 0; i--) {
            if (reservas.get(i).socio == socio) {
                reservas.remove(i);
            }
        }

        actualizarTablaSocios();
        actualizarCombos();
        actualizarPantallas();
        limpiar();
    }

    private void limpiar() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEdad.setText("");
        cbCuota.setSelectedIndex(0);
        tabla.clearSelection();
    }

    private void actualizarTablaSocios() {
        modelo.setRowCount(0);

        for (Socio socio : socios) {
            modelo.addRow(new Object[]{
                socio.nombre,
                socio.apellidos,
                socio.telefono,
                socio.edad,
                socio.cuota
            });
        }
    }

    private JPanel crearReservas() {
        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
        cbSocio = new JComboBox<Socio>();
        cbActividad = new JComboBox<Actividad>();
        cbDia = new JComboBox<String>(new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"});
        spPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

        p.add(new JLabel("Socio:"));
        p.add(cbSocio);
        p.add(new JLabel("Actividad:"));
        p.add(cbActividad);
        p.add(new JLabel("Día:"));
        p.add(cbDia);
        p.add(new JLabel("Número de plazas:"));
        p.add(spPlazas);
        JButton reservar = new JButton("Reservar");
        p.add(new JLabel(""));
        p.add(reservar);
        reservar.addActionListener(e -> reservar());

        return p;
    }

    private void reservar() {
        Socio socio = (Socio) cbSocio.getSelectedItem();
        Actividad actividad = (Actividad) cbActividad.getSelectedItem();
        if (socio == null) {
            JOptionPane.showMessageDialog(this, "Registra primero un socio.");
            return;
        }

        int plazas = (Integer) spPlazas.getValue();
        int ocupadas = contarReservas(actividad);
        
        if (ocupadas + plazas > actividad.aforo) {
            JOptionPane.showMessageDialog(this, "No hay plazas suficientes.");
            return;
        }

        Reserva reserva = new Reserva(
            socio,
            actividad,
            cbDia.getSelectedItem().toString(),
            plazas
        );
        
        reservas.add(reserva);
        JOptionPane.showMessageDialog(this, "Reserva realizada correctamente.");
        actualizarPantallas();
    }

    private int contarReservas(Actividad actividad) {
        int total = 0;
        for (Reserva reserva : reservas) {
            if (reserva.actividad == actividad) {
                total += reserva.plazas;
            }
        }
        return total;
    }

    private void actualizarCombos() {
        cbSocio.removeAllItems();
        for (Socio socio : socios) {
            cbSocio.addItem(socio);
        }

        cbActividad.removeAllItems();
        for (Actividad actividad : actividades) {
            cbActividad.addItem(actividad);
        }
        if (cbActividadOcupacion != null) {

            cbActividadOcupacion.removeAllItems();

            for (Actividad actividad : actividades) {
                cbActividadOcupacion.addItem(actividad);
            }
        }
    }
    
    private void actualizarPantallas() {

        if (grafica != null) {
            grafica.repaint();
        }

        if (barraOcupacion != null) {
            barraOcupacion.iniciarAnimacion();
        }
    }
    
    private JPanel crearGrafica() {
        grafica = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int y = 50;
                for (String actividad : new String[]{"Yoga", "Spinning", "Pilates", "CrossFit"}) {
                    int total = 0;
                    for (Reserva r : reservas) {
                        if (r.actividad.nombre.equals(actividad)) {
                        	total += r.plazas;
                        }
                    }
                    g.setColor(Color.RED);
                    g.fillRect(130, y - 15, total * 30, 20);
                    g.setColor(Color.BLACK);
                    g.drawString(actividad + " (" + total + ")", 20, y);
                    y += 55;
                }
            }
        };

        return grafica;
    }
    
    private JPanel crearOcupacion() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel arriba = new JPanel();
        cbActividadOcupacion = new JComboBox<Actividad>();
        arriba.add(new JLabel("Actividad:"));
        arriba.add(cbActividadOcupacion);
        barraOcupacion = new BarraOcupacion();
        panel.add(arriba, BorderLayout.NORTH);
        panel.add(barraOcupacion, BorderLayout.CENTER);
        cbActividadOcupacion.addActionListener(e -> {
            barraOcupacion.iniciarAnimacion();
        });

        return panel;
    }
    
    private class BarraOcupacion extends JPanel {
        private int porcentaje = 0;
        private int porcentajeObjetivo = 0;
        private Timer timer;

        public BarraOcupacion() {
            setBackground(Color.WHITE);
        }

        public void iniciarAnimacion() {
            if (timer != null) {
                timer.stop();
            }

            Actividad actividad = (Actividad) cbActividadOcupacion.getSelectedItem();

            if (actividad == null) {
                porcentajeObjetivo = 0;

            } else {
                porcentajeObjetivo = contarReservas(actividad) * 100 / actividad.aforo;
            }

            timer = new Timer(20, e -> {

                if (porcentaje < porcentajeObjetivo) {
                    porcentaje++;
                } else if (porcentaje > porcentajeObjetivo) {
                    porcentaje--;
                } else {
                    timer.stop();
                }

                repaint();
            });

            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            int alto = 300;
            int ancho = 100;

            int x = (getWidth() - ancho) / 2;
            int y = 60;

            g2.setColor(Color.LIGHT_GRAY);
            g2.drawRect(x, y, ancho, alto);

            int altoRelleno = alto * porcentaje / 100;

            if (porcentaje < 40) {
                g2.setColor(Color.GREEN);

            } else if (porcentaje < 75) {
                g2.setColor(Color.ORANGE);

            } else {
                g2.setColor(Color.RED);
            }

            g2.fillRect(
                    x + 1,
                    y + alto - altoRelleno,
                    ancho - 1,
                    altoRelleno
            );

            g2.setColor(Color.BLACK);
            g2.drawString(
                    "Ocupación: " + porcentaje + "%",
                    x - 25,
                    y + alto + 30
            );
        }
    }

    private class Socio {
        String nombre;
        String apellidos;
        String telefono;
        int edad;
        String cuota;

        public Socio(String nombre, String apellidos, String telefono, int edad, String cuota) {
            this.nombre = nombre;
            this.apellidos = apellidos;
            this.telefono = telefono;
            this.edad = edad;
            this.cuota = cuota;
        }

        public String toString() {
            return nombre + " " + apellidos;
        }
    }

    private class Actividad {
        String nombre;
        int aforo;
        public Actividad(String nombre, int aforo) {
            this.nombre = nombre;
            this.aforo = aforo;
        }
        
        public String toString() {
            return nombre + " (aforo: " + aforo + ")";
        }
    }

    private class Reserva {
        Socio socio;
        Actividad actividad;
        String dia;
        int plazas;

        public Reserva(Socio socio, Actividad actividad, String dia, int plazas) {
            this.socio = socio;
            this.actividad = actividad;
            this.dia = dia;
            this.plazas = plazas;
        }
    }

    public static void main(String[] args) {
        SportFuentes v = new SportFuentes();
        v.setVisible(true);
    }
}