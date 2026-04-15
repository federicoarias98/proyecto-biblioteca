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

        setTitle("Sistema de Biblioteca - Corte 2 (Árboles Binarios)");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 245, 250));

        // --- ENCABEZADO ---
        JLabel lblTitulo = new JLabel("🌳 Gestión con Árboles Binarios de Búsqueda", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(20, 50, 100));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- PANEL DE BOTONES ---
        JPanel panelBotones = new JPanel(new GridLayout(6, 1, 10, 15));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        panelBotones.setOpaque(false);

        JButton btnRegLibro = crearBoton("🌳 Insertar en Árbol", new Color(39, 174, 96));
        JButton btnRegUsuario = crearBoton("👤 Registrar Usuario", new Color(52, 152, 219));
        JButton btnPrestar = crearBoton("🤝 Prestar (Búsqueda BST)", new Color(241, 196, 15));
        JButton btnDevolver = crearBoton("↩️ Devolver Libro", new Color(230, 126, 34));
        JButton btnHistorial = crearBoton("📋 Ver Auditoría (Pila)", new Color(155, 89, 182));
        JButton btnSalir = crearBoton("❌ Salir", new Color(192, 57, 43));

        panelBotones.add(btnRegLibro);
        panelBotones.add(btnRegUsuario);
        panelBotones.add(btnPrestar);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnSalir);
        add(panelBotones, BorderLayout.WEST);

        // --- PANTALLA ---
        pantallaConsola = new JTextArea();
        pantallaConsola.setEditable(false);
        pantallaConsola.setFont(new Font("Consolas", Font.PLAIN, 15));
        pantallaConsola.setBackground(new Color(30, 30, 30));
        pantallaConsola.setForeground(new Color(0, 255, 127)); // Verde consola
        pantallaConsola.setMargin(new Insets(10, 10, 10, 10));
        
        pantallaConsola.setText("INICIO CORTE 2: Catálogo migrado a Árbol Binario de Búsqueda (BST).\n\n");

        JScrollPane scrollPane = new JScrollPane(pantallaConsola);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Monitor de Eficiencia Algorítmica"));
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS ---
        btnRegLibro.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN (Clave del Árbol):");
            if (isbn == null || isbn.isEmpty()) return;
            String titulo = JOptionPane.showInputDialog(this, "Título del Libro:");
            String[] cats = sistema.getCategorias();
            String cat = (String) JOptionPane.showInputDialog(this, "Categoría:", "Categoría", JOptionPane.QUESTION_MESSAGE, null, cats, cats[0]);
            
            if(titulo != null && cat != null) {
                agregarLog(sistema.registrarLibro(isbn, titulo, cat));
            }
        });

        btnRegUsuario.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "ID Usuario:");
            String nombre = JOptionPane.showInputDialog(this, "Nombre:");
            if(id != null && nombre != null) {
                agregarLog(sistema.registrarUsuario(id, nombre));
            }
        });

        btnPrestar.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN a buscar en el Árbol:");
            String idUsr = JOptionPane.showInputDialog(this, "ID del usuario:");
            if(isbn != null && idUsr != null) {
                agregarLog(sistema.prestarLibro(isbn, idUsr));
            }
        });

        btnDevolver.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN del libro:");
            if(isbn != null) {
                agregarLog(sistema.devolverLibro(isbn));
            }
        });

        btnHistorial.addActionListener(e -> {
            agregarLog("\n--- AUDITORÍA DE ESTRUCTURAS ---");
            agregarLog(sistema.obtenerHistorial());
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void agregarLog(String mensaje) {
        pantallaConsola.append(mensaje + "\n");
        pantallaConsola.setCaretPosition(pantallaConsola.getDocument().getLength());
    }
}