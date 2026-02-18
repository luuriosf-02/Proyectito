package negocionasilvia.nasilvia.repositorio;
import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;
import negocionasilvia.nasilvia.repositorio.Irepositorio.IRepoProducs;
import negocionasilvia.nasilvia.rowMapper.RowMapperProduc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RepoProducs implements IRepoProducs {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    RowMapperProduc rowMapperProduc;

    public RepoProducs(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    // para insertar producto (Create)
    public void CreateProduc(Product product){
        String sql = """
            INSERT INTO producto (nombre, precio)
            VALUES (?, ?)
            RETURNING id
        """;
        jdbcTemplate.queryForObject(sql, Integer.class, product.getName(), product.getPrize());
    }

    @Override
    //para obtener todos los productos
    public List<Product> LeerTodos(){
        String sql = """
                SELECT id, nombre, precio FROM producto
                """;
        return jdbcTemplate.query(sql, rowMapperProduc);
    }

    @Override
    // para buscar por id
    public Product findByID(int id){
        String sql = "SELECT id, nombre, precio from producto WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapperProduc, id);
    }


    @Override
    public int ModProduc(int id, RequestsProduct request) {
        if (request.getName() != null && request.getPrize() != 0) {
            String sql = "UPDATE producto SET nombre = ?, precio = ? WHERE id = ?";
            return jdbcTemplate.update(sql, request.getName(), request.getPrize(), id);
        }
        else if (request.getName() == null && request.getPrize() != 0) {
            String sql = "UPDATE producto SET precio = ? WHERE id = ?";
            return jdbcTemplate.update(sql, request.getPrize(), id);
        }
        else if (request.getPrize() == 0 && request.getName() != null) {
            String sql = "UPDATE producto SET nombre = ? WHERE id = ?";
            return jdbcTemplate.update(sql, request.getName(), id);
        }
        throw new IllegalArgumentException("No se enviaron campos para actualizar");
    }

    @Override
    public String DeleteProd(int id) {
        String sql = "DELETE from producto WHERE id = ?";
        int filas_afectadas = jdbcTemplate.update(sql, id);  // el metodo UPDATE devuelve la cantidad de Filas afectadas, devuelve 1 porque siempre eliminar 1 objeto
        if (filas_afectadas == 0) {
            return "No se encontro el producto kp, pone bien el ID.";
        }
        return "Producto eliminado exitosamente c:";
    }
}
