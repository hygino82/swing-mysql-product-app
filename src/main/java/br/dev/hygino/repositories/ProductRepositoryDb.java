package br.dev.hygino.repositories;

import br.dev.hygino.database.DbConnection;
import br.dev.hygino.model.Product;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryDb implements ProductRepository {

    private static volatile ProductRepositoryDb instance;
    private final DbConnection db = DbConnection.getInstance();

    public static ProductRepositoryDb getInstance() {
        if (instance == null) {
            synchronized (ProductRepositoryDb.class) {
                if (instance == null) {
                    instance = new ProductRepositoryDb();
                }
            }
        }
        return instance;
    }

    private ProductRepositoryDb() {
    }

    @Override
    public List<Product> getAllProducts() {
        final var sql = "SELECT * FROM tb_product";
        List<Product> products = new ArrayList<>();
        Connection conn = db.getConnection();

        if (conn == null) {
            conn = db.getConnection();
            if (conn == null) {
                throw (new RuntimeException("Conexão nula!"));
            }
        }

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setCreatedAt(rs.getObject("createdAt", LocalDateTime.class));
                product.setUpdatedAt(rs.getObject("updatedAt", LocalDateTime.class));
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar produtos: " + e.getMessage());
        }

        return products;
    }
}
