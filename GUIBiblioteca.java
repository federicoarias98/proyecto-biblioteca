import javax.swing.*;
import java.awt.*;

public class GUIBiblioteca extends JFrame {
    private SistemaBiblioteca sistema;
    private JTextArea pantallaConsola;

    public GUIBiblioteca() {
        sistema = new SistemaBiblioteca();
        
        // Cargar datos iniciales
        sistema.registrarUsuario("1001", "Federico Arias Ruiz");
        sistema.registrarLibro("999", "Estructuras de Datos", "Tecnología");

        // Configuración de la ventana principal
        setTitle("Sistema de Biblioteca - Estructura de Datos (Iberoamericana)");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en la pantalla
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 245, 250)); // Color de fondo azul claro

        // --- ENCABEZADO ---
        JLabel lblTitulo = new JLabel("📚 Gestión de Biblioteca Estructuras de Datos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(20, 50, 100));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- PANEL DE BOTONES (Izquierda) ---
        JPanel panelBotones = new JPanel(new GridLayout(6, 1, 10, 15));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        panelBotones.setOpaque(false);

        JButton btnRegLibro = crearBoton("📖 Registrar Libro", new Color(46, 204, 113));
        JButton btnRegUsuario = crearBoton("👤 Registrar Usuario", new Color(52, 152, 219));
        JButton btnPrestar = crearBoton("🤝 Prestar / Reservar", new Color(241, 196, 15));
        JButton btnDevolver = crearBoton("↩️ Devolver Libro", new Color(230, 126, 34));
        JButton btnHistorial = crearBoton("📋 Ver Auditoría (Pila)", new Color(155, 89, 182));
        JButton btnSalir = crearBoton("❌ Salir", new Color(231, 76, 60));

        panelBotones.add(btnRegLibro);
        panelBotones.add(btnRegUsuario);
        panelBotones.add(btnPrestar);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnSalir);
        
        add(panelBotones, BorderLayout.WEST);

        // --- PANTALLA DE RESULTADOS (Centro) ---
        pantallaConsola = new JTextArea();
        pantallaConsola.setEditable(false);
        pantallaConsola.setFont(new Font("Consolas", Font.PLAIN, 15));
        pantallaConsola.setBackground(new Color(40, 44, 52)); // Modo oscuro para la consola
        pantallaConsola.setForeground(new Color(171, 178, 191));
        pantallaConsola.setMargin(new Insets(10, 10, 10, 10));
        
        pantallaConsola.setText("Bienvenido, Federico. Sistema iniciado correctamente.\nDatos de prueba cargados en las Listas.\n\n");

        JScrollPane scrollPane = new JScrollPane(pantallaConsola);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Log de Operaciones del Sistema"));
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS DE LOS BOTONES ---

        btnRegLibro.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "Ingrese ISBN:");
            if (isbn == null || isbn.isEmpty()) return;
            String titulo = JOptionPane.showInputDialog(this, "Ingrese Título:");
            String[] cats = sistema.getCategorias();
            String cat = (String) JOptionPane.showInputDialog(this, "Seleccione Categoría:", "Categoría", JOptionPane.QUESTION_MESSAGE, null, cats, cats[0]);
            
            if(titulo != null && cat != null) {
                String msj = sistema.registrarLibro(isbn, titulo, cat);
                agregarLog(msj);
            }
        });

        btnRegUsuario.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Ingrese ID o Cédula:");
            if (id == null || id.isEmpty()) return;
            String nombre = JOptionPane.showInputDialog(this, "Ingrese Nombre Completo:");
            if(nombre != null) {
                String msj = sistema.registrarUsuario(id, nombre);
                agregarLog(msj);
            }
        });

        btnPrestar.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN del libro a solicitar:");
            if (isbn == null || isbn.isEmpty()) return;
            String idUsr = JOptionPane.showInputDialog(this, "ID del usuario solicitante:");
            if(idUsr != null) {
                String msj = sistema.prestarLibro(isbn, idUsr);
                agregarLog(msj);
            }
        });

        btnDevolver.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN del libro a devolver:");
            if(isbn != null && !isbn.isEmpty()) {
                String msj = sistema.devolverLibro(isbn);
                agregarLog(msj);
            }
        });

        btnHistorial.addActionListener(e -> {
            agregarLog("\n--- HISTORIAL DE TRANSACCIONES (LIFO) ---");
            agregarLog(sistema.obtenerHistorial());
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    // Método auxiliar para diseñar los botones
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Método para imprimir en la pantalla de la GUI
    private void agregarLog(String mensaje) {
        pantallaConsola.append(mensaje + "\n");
        // Auto-scroll hacia abajo
        pantallaConsola.setCaretPosition(pantallaConsola.getDocument().getLength());
    }
}