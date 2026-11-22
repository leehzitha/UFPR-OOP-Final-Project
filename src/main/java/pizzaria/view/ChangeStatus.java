package pizzaria.view;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;
import pizzaria.controller.OrderController;
import pizzaria.model.Client;
import pizzaria.model.Order;

/**
 * Tela de alteração de status do pedido.
 *
 * @author dias
 */
public class ChangeStatus extends JPanel {

    private final Order orderToChange;
    private final ListOrders listOrdersScreen;
    private final OrderController orderController;
    private final JPanel lastBeforeScreen;

    private JComboBox<String> comboStatus;

    public ChangeStatus(Order orderToChange,
                        ListOrders listOrdersScreen,
                        OrderController orderController,
                        JPanel lastBeforeScreen) {
        this.orderToChange = orderToChange;
        this.listOrdersScreen = listOrdersScreen;
        this.orderController = orderController;
        this.lastBeforeScreen = lastBeforeScreen;
        initComponents();
    }

    private void initComponents() {
        Client client = orderToChange.getClient();

        JLabel title = new JLabel("Pedido #" + orderToChange.getId());
        Theme.title(title);

        JLabel status = new JLabel("Status atual: " + orderToChange.getOrderStatus());
        status.setForeground(Theme.WARNING);

        JLabel clientName = new JLabel("Cliente: " + client.getName() + " " + client.getLastname());
        JLabel clientPhone = new JLabel("Telefone: " + client.getTelephone());
        JLabel total = new JLabel(String.format("Total: R$ %.2f", orderToChange.getSubtotal()));
        clientPhone.setForeground(UIManager.getColor("Label.disabledForeground"));

        JLabel lblNew = new JLabel("Novo status");
        comboStatus = new JComboBox<>(new String[]{"A CAMINHO", "ENTREGUE"});

        JButton btnCancel = new JButton("Cancelar");
        btnCancel.addActionListener(evt -> backToList());
        JButton btnSave = new JButton("Alterar");
        Theme.primary(btnSave);
        btnSave.addActionListener(evt -> saveStatus());

        JPanel buttons = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(btnCancel);
        buttons.add(btnSave);

        // Cartão centralizado
        JPanel card = new JPanel(new GridBagLayout());
        card.setOpaque(false); // o cartão branco vem da MainFrame
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        c.insets = new Insets(0, 0, 2, 0);
        card.add(title, c);
        c.insets = new Insets(0, 0, 16, 0);
        card.add(status, c);
        c.insets = new Insets(0, 0, 4, 0);
        card.add(clientName, c);
        card.add(clientPhone, c);
        c.insets = new Insets(0, 0, 16, 0);
        card.add(total, c);
        c.insets = new Insets(0, 0, 4, 0);
        card.add(lblNew, c);
        c.insets = new Insets(0, 0, 20, 0);
        card.add(comboStatus, c);
        c.insets = new Insets(0, 0, 0, 0);
        card.add(buttons, c);

        setLayout(new GridBagLayout());
        add(card);
    }

    private void saveStatus() {
        String newStatus = comboStatus.getSelectedItem().toString();
        if (orderController.updateOrderStatus(orderToChange, newStatus)) {
            listOrdersScreen.carregarTabelaPedidos();
            backToList();
        }
    }

    private void backToList() {
        javax.swing.JFrame window = (javax.swing.JFrame) javax.swing.SwingUtilities.getWindowAncestor(this);
        window.setContentPane(listOrdersScreen);
        window.revalidate();
        window.repaint();
    }
}
