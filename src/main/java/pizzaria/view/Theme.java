package pizzaria.view;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.plaf.DimensionUIResource;
import javax.swing.plaf.InsetsUIResource;

/**
 * FlatLaf + paleta da pizzaria
 *
 * chame {@link #install()} uma vez no main, antes de criar qualquer tela.
 * Nas telas, chame os helpers (primary, danger, title...) logo depois do
 * initComponents(), assim o código gerado pelo NetBeans não precisa mudar.
 */
public final class Theme {

    public static final Color PRIMARY = new Color(0x2E8B57);
    public static final Color DANGER = new Color(0xD64545);
    public static final Color WARNING = new Color(0xE0802A);

    private Theme() {
    }

    public static void install() {
        FlatLaf.setGlobalExtraDefaults(Map.of("@accentColor", "#2E8B57"));
        FlatLightLaf.setup();

        // border radius nos botoes
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Button.margin", new InsetsUIResource(6, 16, 6, 16));

        UIManager.put("Table.rowHeight", 28);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.intercellSpacing", new DimensionUIResource(0, 1));
        UIManager.put("TableHeader.height", 32);

        UIManager.put("ScrollBar.showButtons", false);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.width", 10);
    }

    // ---------- Botões ----------

    public static void primary(AbstractButton b) {
        solid(b, PRIMARY);
    }

    public static void danger(AbstractButton b) {
        solid(b, DANGER);
    }

    public static void warning(AbstractButton b) {
        solid(b, WARNING);
    }

    public static void neutral(AbstractButton b) {
        b.setBackground(UIManager.getColor("Button.background"));
        b.setForeground(UIManager.getColor("Button.foreground"));
        removeStyle(b, SOLID_STYLE);
    }

    /** Chave usada para marcar botões de navegação (ver {@link #nav}). */
    public static final String NAV_KEY = "pizzaria.nav";

    public static void nav(AbstractButton b) {
        b.putClientProperty(NAV_KEY, Boolean.TRUE);
    }

    public static void large(AbstractButton b) {
        addStyle(b, "margin: 10,22,10,22; font: +2");
    }

    private static final String SOLID_STYLE = "borderWidth: 0; focusWidth: 0; font: bold";

    private static void solid(AbstractButton b, Color color) {
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        removeStyle(b, SOLID_STYLE); // evita duplicar se chamado mais de uma vez
        addStyle(b, SOLID_STYLE);
    }

    private static void addStyle(JComponent c, String style) {
        Object current = c.getClientProperty("FlatLaf.style");
        c.putClientProperty("FlatLaf.style", current == null ? style : current + "; " + style);
    }

    private static void removeStyle(JComponent c, String style) {
        Object current = c.getClientProperty("FlatLaf.style");
        if (current == null) {
            return;
        }
        String rest = current.toString().replace("; " + style, "").replace(style, "").trim();
        if (rest.startsWith(";")) {
            rest = rest.substring(1).trim();
        }
        c.putClientProperty("FlatLaf.style", rest.isEmpty() ? null : rest);
    }

    // ---------- Textos ----------

    public static void title(JLabel l) {
        l.setFont(UIManager.getFont("h2.font"));
    }

    public static void hero(JLabel l) {
        l.setFont(UIManager.getFont("h0.font"));
        l.setForeground(PRIMARY);
    }

    public static void section(JLabel l) {
        l.setFont(UIManager.getFont("h4.font"));
        l.setForeground(UIManager.getColor("Label.disabledForeground"));
    }

    // ---------- Campos ----------

    public static void placeholder(JTextField f, String text) {
        f.putClientProperty("JTextField.placeholderText", text);
    }

    public static void search(JTextField f, String text) {
        placeholder(f, text);
        f.putClientProperty("JTextField.showClearButton", true);
    }

    // ---------- Containers ----------

    public static void card(javax.swing.JPanel p) {
        p.putClientProperty("FlatLaf.style", "arc: 16; background: #FFFFFF");
        p.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 26, 22, 26));
    }

    public static void resetBackground(JComponent c) {
        c.setBackground(UIManager.getColor("Panel.background"));
    }
}
