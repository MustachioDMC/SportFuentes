import javax.swing.*;

public class SportFuentes extends JFrame {
    public SportFuentes() {
        setTitle("SportFuentes");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SportFuentes ventana = new SportFuentes();
        ventana.setVisible(true);
    }
}