import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Ejecutamos la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GUIBiblioteca ventana = new GUIBiblioteca();
                ventana.setVisible(true);
            }
        });
    }
}