import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Desktop;
import java.net.URI;

/**
 * Proyecto: BuildTrack
 * Integrantes:
 * - Espinoza Solis Mairely Itzel
 * - Hernandez Malagon Daniel
 * - Leonar Serrano Johan Joshua
 * - Peña Ortíz Cesar David
 * - Peralta Gallardo Daniela
 * - Serrano Jiménez Jostin Kiroshi
 */
public class PA_Progra extends JFrame {

    // Paleta de colores
    private final Color COLOR_PRIMARIO = new Color(26, 26, 26);     // #1A1A1A
    private final Color COLOR_SECUNDARIO = new Color(44, 62, 80);   // #2C3E50
    private final Color COLOR_ACENTO = new Color(255, 107, 0);      // #FF6B00
    private final Color COLOR_FONDO = new Color(240, 242, 245);     // Fondo gris claro
    private final Color COLOR_CARD = Color.WHITE;

    public PA_Progra() {
        setTitle("Buildtrack");
        setSize(900, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(COLOR_FONDO);

        // Contenedor principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(COLOR_FONDO);
        mainPanel.setBorder(new EmptyBorder(30, 50, 30, 50));

        // Secciones extendidas
        mainPanel.add(crearCaja("Generalidades del Proyecto", 
            "Empresa: InfraData | Eslogan: \"Transparencia que construye\"\n\n" +
            "BuildTrack es una plataforma innovadora diseñada para transformar la gestión digital de proyectos de infraestructura. " +
            "Nuestra solución centraliza el control financiero, el seguimiento de obra y la transparencia para el cliente final.\n\n" +
            "Lo que nos diferencia:\n" +
            "• Servicio Integral 'Llave en Mano': Gestionamos desde el marco legal hasta el montaje final.\n" +
            "• Digitalización de la Experiencia: Permite visualizar el progreso y personalizar el producto mediante recorridos virtuales.\n" +
            "• Calidad Controlada: Reducción de defectos mediante procesos de manufactura industrializada."));

        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(crearCaja("Misión y Visión", 
            "Misión: Optimizar la gestión de capital en proyectos de infraestructura, promoviendo eficiencia, transparencia y control " +
            "mediante soluciones digitales inteligentes que faciliten la toma de decisiones.\n\n" +
            "Visión: Ser la plataforma líder en gestión integral, reconocida por su innovación tecnológica, confiabilidad " +
            "y capacidad de transformar la forma en que se administran las inversiones en construcción."));

        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        mainPanel.add(crearCaja("Objetivo Central", 
            "Desarrollar una aplicación web que permita almacenar, gestionar y organizar todos los recursos necesarios en una obra. " +
            "Esto incluye el control estricto de:\n" +
            "• Gastos de materiales y flujo de efectivo.\n" +
            "• Registro de tipos y cantidades de materiales.\n" +
            "• Gestión y pago del personal de obra.\n\n" +
            "El fin último es lograr una organización óptima, evitar pérdidas económicas y maximizar el rendimiento de la inversión."));

        // Footer con botones
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        footer.setBackground(COLOR_FONDO);
        
        footer.add(crearBoton("Mapa de Navegación", "https://www.figma.com/site/h5wanbdNvwI4A2VGYfDkuY/BuildTrack?node-id=0-1&p=f&t=OomPXyvtfeVl0o0v-0"));
        footer.add(crearBoton("Look and Feel", "https://www.figma.com/site/h5wanbdNvwI4A2VGYfDkuY/BuildTrack?node-id=0-1&p=f&t=OomPXyvtfeVl0o0v-0"));
        footer.add(crearBoton("Sitio Web", "https://ensaladacesardavid.github.io/BuildTrack/public/paginaprincipal.html"));

        add(new JScrollPane(mainPanel), BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel crearCaja(String titulo, String contenido) {
        JPanel caja = new JPanel(new BorderLayout(15, 15));
        caja.setBackground(COLOR_CARD);
        caja.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(30, 30, 30, 30)));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(COLOR_SECUNDARIO);

        JTextArea area = new JTextArea(contenido);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("SansSerif", Font.PLAIN, 16));
        area.setBackground(COLOR_CARD);
        area.setForeground(new Color(60, 60, 60));

        caja.add(lblTitulo, BorderLayout.NORTH);
        caja.add(area, BorderLayout.CENTER);
        return caja;
    }

    private JButton crearBoton(String texto, String url) {
        JButton btn = new JButton(texto);
        btn.setBackground(COLOR_ACENTO);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(15, 30, 15, 30));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PA_Progra().setVisible(true));
    }
}