package negocionasilvia.nasilvia.rowMapper;

import negocionasilvia.nasilvia.models.dto.Product;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;



import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class RowMapperProduc implements RowMapper<Product>  {
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setName(rs.getString("nombre"));
            product.setPrize(rs.getDouble("precio"));
            return product;
    }
}
