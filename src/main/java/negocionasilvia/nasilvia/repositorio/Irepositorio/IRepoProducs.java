package negocionasilvia.nasilvia.repositorio.Irepositorio;

import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;

import java.util.List;

public interface IRepoProducs {
    public void CreateProduc(Product product);
    public Product findByID(int id);
    public List<Product> LeerTodos ();
    public int ModProduc (int id, RequestsProduct request);
    public String DeleteProd (int id);
}
