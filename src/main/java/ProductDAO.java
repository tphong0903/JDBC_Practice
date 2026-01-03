import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    String url = "jdbc:mysql://localhost:3306/haohao_store?";
    String name = "root";
    String pass = "Phongga088@";
    public int addProduct(Product product){
        try(Connection connection = DriverManager.getConnection(url,name,pass)) {
            String query ="Insert into products(ID, productName,productType,brand,cost,quantity,image_url) VALUES (?, ?,?, ?,?, ?, ?)";
            PreparedStatement ps =  connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1,product.getId());
            ps.setString(2,product.getProductName());
            ps.setString(3,product.getProductType());
            ps.setString(4,product.getBrand());
            ps.setDouble(5,product.getCost());
            ps.setInt(6,product.getQuantity());
            ps.setString(7,product.getImageUrl());

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                return generatedId;
            }

        } catch (SQLException e){
            System.err.println(e.getMessage());
        }
        return 0;
    }

    public int updateProduct(Product product){
        try(Connection connection = DriverManager.getConnection(url,name,pass)) {
            String query ="Update products set ID=?, productName=?,productType=?,brand=?,cost=?,quantity=?,image_url=? where ID = ?";
            PreparedStatement ps =  connection.prepareStatement(query);
            ps.setInt(1,product.getId());
            ps.setString(2,product.getProductName());
            ps.setString(3,product.getProductType());
            ps.setString(4,product.getBrand());
            ps.setDouble(5,product.getCost());
            ps.setInt(6,product.getQuantity());
            ps.setString(7,product.getImageUrl());
            ps.setInt(8,product.getId());

            return ps.executeUpdate();

        } catch (SQLException e){
            System.err.println(e.getMessage());
        }
        return 0;
    }

    public List<Product> getAllProduct(){
        try(Connection connection = DriverManager.getConnection(url,name,pass)) {
            List<Product> list = new ArrayList<>();
            String query ="SELECT * from products ";
            PreparedStatement ps =  connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getInt("ID"),
                        rs.getString("productName"),
                        rs.getString("productType"),
                        rs.getString("brand"),
                        rs.getDouble("cost"),
                        rs.getInt("quantity"),
                        rs.getString("image_url")
                ));
            }
            return list;
        } catch (SQLException e){
            System.err.println(e.getMessage());
        }
        return null;
    }

    public Product findProductByID(int id){
        try(Connection connection = DriverManager.getConnection(url,name,pass)) {
            String query ="SELECT * from products ";
            PreparedStatement ps =  connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Product(rs.getInt("ID"),
                        rs.getString("productName"),
                        rs.getString("productType"),
                        rs.getString("brand"),
                        rs.getDouble("cost"),
                        rs.getInt("quantity"),
                        rs.getString("image_url")
                );
            }
        } catch (SQLException e){
            System.err.println(e.getMessage());
        }
        return null;
    }
}
