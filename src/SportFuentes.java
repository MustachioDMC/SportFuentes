import java.awt.*;
import javax.swing.*;

public class SportFuentes extends JFrame {
    public SportFuentes() {
        setTitle("SportFuentes - Gestión de un centro deportivo");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Opciones");
        JMenuItem salir = new JMenuItem("Salir");
        salir.addActionListener(e -> System.exit(0));
        menu.add(salir);
        barra.add(menu);
        setJMenuBar(barra);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Socios", new JPanel());
        pestanas.addTab("Reservas", new JPanel());
        pestanas.addTab("Gráficas", new JPanel());
        pestanas.addTab("Ocupación", new JPanel());
        add(pestanas);
    }

    public static void main(String[] args) {
        SportFuentes ventana = new SportFuentes();
        ventana.setVisible(true);
    }
}