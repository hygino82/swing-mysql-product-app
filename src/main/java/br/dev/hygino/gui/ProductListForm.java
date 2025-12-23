package br.dev.hygino.gui;

import br.dev.hygino.dto.ResponseProductDto;
import br.dev.hygino.services.ProductService;
import java.awt.BorderLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProductListForm extends JFrame {

    private static ProductListForm instance;

    public static ProductListForm getInstance(ProductService service) {
        if (service == null) {
            throw new IllegalArgumentException("A instãncia de ProductService está nula!");
        }
        if (instance == null) {
            instance = new ProductListForm(service);
        }
        return instance;
    }
    private final String[] tableHeader = {
        "Id",
        "Nome",
        "Preço",
        "Criado",
        "Atualizado",
        "Açoẽs"
    };

    private final ProductService service;

    //private JLabel lbTitle;
    private JTable tbProduct;

    private ProductListForm(ProductService service) {
        this.service = service;
        windowConfig();
        loadProducts();
    }

    private void windowConfig() {
        setTitle("Lista de Produtos");
        setSize(720, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setVisible(true);
        setLocationRelativeTo(null);

        //lbTitle = new JLabel("Lista de produtos");
        //add(lbTitle, BorderLayout.NORTH);

        tbProduct = new JTable();
        tbProduct.setModel(new DefaultTableModel(tableHeader, 0));
        add(new JScrollPane(tbProduct), BorderLayout.CENTER);
    }

    private String formatDate(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dateTime.format(formatter);
    }

    private void loadProducts() {
        try {
            final List<ResponseProductDto> products = service.getProducts();
            DefaultTableModel model = (DefaultTableModel) tbProduct.getModel();
            model.setRowCount(0);

            for (var product : products) {
                model.addRow(new Object[]{
                    product.id(),
                    product.name(),
                    product.price(),
                    formatDate(product.createdAt()),
                    product.updatedAt() == null ? "-" : formatDate(product.updatedAt())
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar produtos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
