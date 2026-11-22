package pizzaria.view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractButton;
import javax.swing.Box;
import java.awt.Insets;
import java.awt.LayoutManager;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;

/**
 * Janela principal da aplicação.
 *
 * As telas trocam de conteúdo com setContentPane(tela). Aqui cada tela é
 * colocada dentro de um painel que a mantém centralizada no tamanho natural,
 * inclusive em tela cheia. Se a janela for menor que a tela, ela encolhe até
 * caber, em vez de ser cortada.
 */
public class MainFrame extends JFrame {

    private static final String NAV_LIST_KEY = "pizzaria.navList";

    public MainFrame(String title) {
        super(title);
    }

    @Override
    public void setContentPane(Container screen) {
        // Cartão branco com padding em volta da tela (tipo uma "div")
        JPanel card = new JPanel(new BorderLayout());
        Theme.card(card);
        makeTransparent(screen);

        // Botões de navegação (Início, Voltar...) saem do cartão e vão para cima dele
        List<AbstractButton> navButtons = navButtonsOf(screen);
        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        navBar.setOpaque(false);
        for (AbstractButton b : navButtons) {
            if (navBar.getComponentCount() > 0) {
                navBar.add(Box.createHorizontalStrut(8));
            }
            navBar.add(b);
        }

        card.add(screen);

        JPanel page = new JPanel(new BorderLayout(0, 10));
        page.setOpaque(false);
        if (!navButtons.isEmpty()) {
            page.add(navBar, BorderLayout.NORTH);
        }
        page.add(card, BorderLayout.CENTER);

        // Fundo cinza, com tudo centralizado
        JPanel centered = new JPanel(new CenterLayout());
        centered.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        centered.add(page);
        super.setContentPane(centered);
    }

    /**
     * Para cada botão marcado com Theme.nav() na tela, cria uma cópia para a
     * barra de cima. O original fica escondido na tela (o layout do NetBeans
     * ignora componentes invisíveis) e a cópia só aciona o original, então a
     * ação continua sendo a da própria tela.
     *
     * As cópias ficam guardadas na tela, para reaproveitar quando ela for
     * mostrada de novo (ex.: ao clicar em "Voltar").
     */
    @SuppressWarnings("unchecked")
    private static List<AbstractButton> navButtonsOf(Container screen) {
        if (!(screen instanceof JComponent jc)) {
            return new ArrayList<>();
        }
        Object saved = jc.getClientProperty(NAV_LIST_KEY);
        if (saved != null) {
            return (List<AbstractButton>) saved;
        }
        List<AbstractButton> originals = new ArrayList<>();
        collectNav(screen, originals);

        List<AbstractButton> copies = new ArrayList<>();
        for (AbstractButton original : originals) {
            JButton copy = new JButton(original.getText());
            copy.setToolTipText(original.getToolTipText());
            copy.addActionListener(evt -> original.doClick(0));
            original.setVisible(false);
            copies.add(copy);
        }
        jc.putClientProperty(NAV_LIST_KEY, copies);
        return copies;
    }

    private static void collectNav(Container c, List<AbstractButton> found) {
        for (Component child : c.getComponents()) {
            if (child instanceof AbstractButton b && Boolean.TRUE.equals(b.getClientProperty(Theme.NAV_KEY))) {
                found.add(b);
            } else if (child instanceof Container sub) {
                collectNav(sub, found);
            }
        }
    }

    /** Painéis da tela deixam de pintar fundo cinza, para o branco do cartão aparecer. */
    private static void makeTransparent(Container c) {
        if (c instanceof JPanel || c instanceof JToolBar) {
            ((JComponent) c).setOpaque(false);
        }
        for (Component child : c.getComponents()) {
            if (child instanceof Container sub && !(child instanceof JScrollPane)) {
                makeTransparent(sub);
            }
        }
    }

    /** Centraliza o único filho, com tamanho = min(preferido, disponível). */
    private static class CenterLayout implements LayoutManager {

        @Override
        public void layoutContainer(Container parent) {
            if (parent.getComponentCount() == 0) {
                return;
            }
            Component child = parent.getComponent(0);
            Insets in = parent.getInsets();
            int availW = parent.getWidth() - in.left - in.right;
            int availH = parent.getHeight() - in.top - in.bottom;
            Dimension pref = child.getPreferredSize();
            int w = Math.min(pref.width, availW);
            int h = Math.min(pref.height, availH);
            child.setBounds(in.left + (availW - w) / 2, in.top + (availH - h) / 2, w, h);
        }

        @Override
        public Dimension preferredLayoutSize(Container parent) {
            return parent.getComponentCount() == 0 ? new Dimension() : parent.getComponent(0).getPreferredSize();
        }

        @Override
        public Dimension minimumLayoutSize(Container parent) {
            return parent.getComponentCount() == 0 ? new Dimension() : parent.getComponent(0).getMinimumSize();
        }

        @Override
        public void addLayoutComponent(String name, Component comp) {
        }

        @Override
        public void removeLayoutComponent(Component comp) {
        }
    }
}
