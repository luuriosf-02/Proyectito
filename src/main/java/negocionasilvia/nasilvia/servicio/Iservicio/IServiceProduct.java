package negocionasilvia.nasilvia.servicio.Iservicio;

import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;
import negocionasilvia.nasilvia.models.responds.RespondsProductData;
import negocionasilvia.nasilvia.models.responds.RespondsProductFindByID;

public interface IServiceProduct {
    public String CreateProduc(Product product);
    public RespondsProductFindByID findById(int id);
    public RespondsProductData LeerTodos ();
    public String ModProduc(int id, RequestsProduct request);
    public String DeleteProd(int id);
}