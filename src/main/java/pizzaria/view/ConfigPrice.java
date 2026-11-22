package pizzaria.view;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dias
 */

import javax.swing.JOptionPane;
import pizzaria.controller.PriceTableController;
import pizzaria.model.PizzaType;
import static pizzaria.model.PizzaType.Premium;
import static pizzaria.model.PizzaType.Simple;
import static pizzaria.model.PizzaType.Special;
import pizzaria.model.PriceTable;

public class ConfigPrice extends javax.swing.JPanel {

    private final PriceTableController priceTableController;
    private javax.swing.JPanel lastScreen;

    public ConfigPrice(PriceTableController priceTableController, javax.swing.JPanel lastScreen) {
        this.priceTableController = priceTableController;
        this.lastScreen = lastScreen;
        initComponents();
        carregarPrecoAtual();
    }

    private void initComponents() {
        jLabelTitle = new javax.swing.JLabel("Gerenciar Preços por cm²");
        jLabelType = new javax.swing.JLabel("Tipo de Pizza:");
        jComboBoxType = new javax.swing.JComboBox<>(PizzaType.values());
        jLabelPrice = new javax.swing.JLabel("Preço por cm²:");
        jTextFieldPrice = new javax.swing.JTextField(10);
        jButtonSalvar = new javax.swing.JButton("Salvar Alteração");
        jButtonVoltar = new javax.swing.JButton("Voltar");

        jComboBoxType.addActionListener(evt -> carregarPrecoAtual());

        jButtonSalvar.addActionListener(evt -> {
            try {
                PizzaType tipoSelecionado = (PizzaType) jComboBoxType.getSelectedItem();
                double novoPreco = Double.parseDouble(jTextFieldPrice.getText().replace(",", "."));

                if (novoPreco <= 0) {
                    JOptionPane.showMessageDialog(this, "O preço deve ser maior que zero.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                priceTableController.updatePrice(tipoSelecionado, novoPreco);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Insira um valor numérico válido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        jButtonVoltar.addActionListener(evt -> {
            if (lastScreen != null) {
                javax.swing.JFrame mainScreen = (javax.swing.JFrame) javax.swing.SwingUtilities.getWindowAncestor(this);
                mainScreen.setContentPane(lastScreen);
                mainScreen.revalidate();
                mainScreen.repaint();
            }
        });

        // Estilo
        Theme.title(jLabelTitle);
        Theme.primary(jButtonSalvar);
        Theme.placeholder(jTextFieldPrice, "0,00");
        javax.swing.JLabel jLabelHint = new javax.swing.JLabel("Valor em R$ cobrado por cm² de pizza");
        Theme.section(jLabelHint);

        javax.swing.JPanel card = new javax.swing.JPanel(new java.awt.GridBagLayout());
        card.setOpaque(false); // o cartão branco vem da MainFrame

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridwidth = 2;
        c.gridy = 0;
        c.insets = new java.awt.Insets(0, 0, 4, 0);
        card.add(jLabelTitle, c);
        c.gridy = 1;
        c.insets = new java.awt.Insets(0, 0, 20, 0);
        card.add(jLabelHint, c);

        c.gridwidth = 1;
        c.insets = new java.awt.Insets(6, 0, 6, 16);
        c.gridy = 2;
        card.add(jLabelType, c);
        c.gridy = 3;
        card.add(jLabelPrice, c);

        c.gridx = 1;
        c.weightx = 1;
        c.insets = new java.awt.Insets(6, 0, 6, 0);
        c.gridy = 2;
        card.add(jComboBoxType, c);
        c.gridy = 3;
        card.add(jTextFieldPrice, c);

        javax.swing.JPanel buttons = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(jButtonVoltar);
        buttons.add(jButtonSalvar);
        c.gridx = 0;
        c.gridy = 4;
        c.gridwidth = 2;
        c.insets = new java.awt.Insets(20, 0, 0, 0);
        card.add(buttons, c);

        setLayout(new java.awt.GridBagLayout());
        add(card);
    }

    private void carregarPrecoAtual() {
        PizzaType tipoSelecionado = (PizzaType) jComboBoxType.getSelectedItem();
        if (tipoSelecionado != null) {
            PriceTable priceTable = priceTableController.getPriceTable();
            double precoAtual = 0;

            switch (tipoSelecionado) {
                case Simple -> precoAtual = priceTable.getSimplePriceBase();
                case Special -> precoAtual = priceTable.getSpecialPriceBase();
                case Premium -> precoAtual = priceTable.getPremiumPriceBase();
            }
            jTextFieldPrice.setText(String.format("%.2f", precoAtual));
        }
    }

    private javax.swing.JButton jButtonSalvar;
    private javax.swing.JButton jButtonVoltar;
    private javax.swing.JComboBox<PizzaType> jComboBoxType;
    private javax.swing.JLabel jLabelPrice;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JLabel jLabelType;
    private javax.swing.JTextField jTextFieldPrice;
}