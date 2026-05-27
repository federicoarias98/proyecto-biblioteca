import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GUIBiblioteca extends JFrame {
    private SistemaBiblioteca sistema;
    private JTextArea pantallaConsola;

    public GUIBiblioteca() {
        sistema = new SistemaBiblioteca();

        // Cargar datos iniciales
        sistema.registrarUsuario("1001", "Federico Arias Ruiz");
        sistema.registrarLibro("999", "Estructuras de Datos", "Tecnología");

        setTitle("Sistema de Biblioteca - Corte 3 (Grafos de Interacción)");
        setSize(900, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 245, 250));

        // --- ENCABEZADO ---
        JLabel lblTitulo = new JLabel("🕸️ Gestión con Grafos de Interacción (Corte 3)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(20, 50, 100));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- PANEL DE BOTONES ---
        JPanel panelBotones = new JPanel(new GridLayout(7, 1, 10, 12));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        panelBotones.setOpaque(false);

        JButton btnRegLibro   = crearBoton("🌳 Insertar en Árbol",              new Color(39, 174, 96));
        JButton btnRegUsuario = crearBoton("👤 Registrar Usuario",              new Color(52, 152, 219));
        JButton btnPrestar    = crearBoton("🤝 Prestar (Búsqueda BST + Grafo)", new Color(241, 196, 15));
        JButton btnDevolver   = crearBoton("↩️ Devolver Libro",                 new Color(230, 126, 34));
        JButton btnGrafo      = crearBoton("🕸️ Ver Red de Interacciones",       new Color(142, 68, 173));
        JButton btnHistorial  = crearBoton("📋 Ver Auditoría (Pila)",           new Color(155, 89, 182));
        JButton btnSalir      = crearBoton("❌ Salir",                          new Color(192, 57, 43));

        panelBotones.add(btnRegLibro);
        panelBotones.add(btnRegUsuario);
        panelBotones.add(btnPrestar);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnGrafo);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnSalir);
        add(panelBotones, BorderLayout.WEST);

        // --- PANTALLA CONSOLA ---
        pantallaConsola = new JTextArea();
        pantallaConsola.setEditable(false);
        pantallaConsola.setFont(new Font("Consolas", Font.PLAIN, 14));
        pantallaConsola.setBackground(new Color(30, 30, 30));
        pantallaConsola.setForeground(new Color(0, 255, 127));
        pantallaConsola.setMargin(new Insets(10, 10, 10, 10));
        pantallaConsola.setText("INICIO CORTE 3: Sistema extendido con Grafo de Interacciones (Lista de Adyacencia).\n\n");

        JScrollPane scrollPane = new JScrollPane(pantallaConsola);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Monitor de Eficiencia Algorítmica"));
        add(scrollPane, BorderLayout.CENTER);

        // --- EVENTOS ---
        btnRegLibro.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN (Clave del Árbol):");
            if (isbn == null || isbn.trim().isEmpty()) return;
            String titulo = JOptionPane.showInputDialog(this, "Título del Libro:");
            if (titulo == null || titulo.trim().isEmpty()) return;
            String[] cats = sistema.getCategorias();
            String cat = (String) JOptionPane.showInputDialog(this, "Categoría:", "Categoría",
                    JOptionPane.QUESTION_MESSAGE, null, cats, cats[0]);
            if (cat != null) {
                agregarLog(sistema.registrarLibro(isbn.trim(), titulo.trim(), cat));
                agregarLog("   [GRAFO] Nodo libro '" + isbn.trim() + "' añadido al grafo.");
            }
        });

        btnRegUsuario.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "ID Usuario:");
            if (id == null || id.trim().isEmpty()) return;
            String nombre = JOptionPane.showInputDialog(this, "Nombre:");
            if (nombre != null && !nombre.trim().isEmpty()) {
                agregarLog(sistema.registrarUsuario(id.trim(), nombre.trim()));
                agregarLog("   [GRAFO] Nodo usuario '" + id.trim() + "' añadido al grafo.");
            }
        });

        btnPrestar.addActionListener(e -> {
            String isbn = JOptionPane.showInputDialog(this, "ISBN a buscar en el Árbol:");
            if (isbn == null || isbn.trim().isEmpty()) return;
            String idUsr = JOptionPane.showInputDialog(this, "ID del usuario:");
            if (idUsr != null && !idUsr.trim().isEmpty()) {
                String resultado = sistema.prestarLibro(isbn.trim(), idUsr.trim());
                agregarLog(resultado);
                if (resultado.startsWith("✅")) {
                    agregarLog("   [GRAFO] Arista creada: Usuario " + idUsr.trim() + " → Libro " + isbn.trim());
                }
            }
        });

        btnDevolver.addActionListener(e -> {
            String idUsr = JOptionPane.showInputDialog(this, "ID del usuario que devuelve:");
            if (idUsr == null || idUsr.trim().isEmpty()) return;
            String isbn = JOptionPane.showInputDialog(this, "ISBN del libro a devolver:");
            if (isbn != null && !isbn.trim().isEmpty()) {
                String resultado = sistema.devolverLibro(idUsr.trim(), isbn.trim());
                agregarLog(resultado);
                agregarLog("   [GRAFO] Arista eliminada: Usuario " + idUsr.trim() + " -x- Libro " + isbn.trim());
            }
        });

        btnGrafo.addActionListener(e -> {
            String userId = JOptionPane.showInputDialog(this, "ID del usuario para consultar su red:");
            if (userId == null || userId.trim().isEmpty()) return;
            List<String> adyacentes = sistema.getGrafo().obtenerAdyacentes(userId.trim());
            agregarLog("\n══════════════════════════════════════════");
            agregarLog("[GRAFO] Analizando adyacencias para usuario: " + userId.trim());
            if (adyacentes.isEmpty()) {
                agregarLog("   → Sin conexiones activas en el grafo para este usuario.");
            } else {
                for (String isbn : adyacentes) {
                    agregarLog("   → Conexión activa con el ejemplar ISBN: " + isbn);
                }
            }
            agregarLog("══════════════════════════════════════════\n");
        });

        btnHistorial.addActionListener(e -> {
            agregarLog("\n--- AUDITORÍA DE ESTRUCTURAS (Pila LIFO) ---");
            agregarLog(sistema.obtenerHistorial());
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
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
