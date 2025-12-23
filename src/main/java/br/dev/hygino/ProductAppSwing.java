package br.dev.hygino;

import br.dev.hygino.gui.ProductListForm;
import br.dev.hygino.services.ProductService;
import javax.swing.SwingUtilities;

public class ProductAppSwing {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            final ProductService service = new ProductService();
            ProductListForm.getInstance(service).show();
        });
    }
}
