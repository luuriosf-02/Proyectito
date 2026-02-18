package negocionasilvia.nasilvia.servicio;
import negocionasilvia.nasilvia.converter.ProductConverter;
import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;
import negocionasilvia.nasilvia.models.responds.RespondsProduct;
import negocionasilvia.nasilvia.models.responds.RespondsProductData;
import negocionasilvia.nasilvia.models.responds.RespondsProductFindByID;
import negocionasilvia.nasilvia.repositorio.Irepositorio.IRepoProducs;
import negocionasilvia.nasilvia.servicio.Iservicio.IServiceProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ServiceProduct implements IServiceProduct{
    @Autowired
    private IRepoProducs producsRepo;
    @Autowired
    private ProductConverter converter;



    public String CreateProduc(Product product){
        producsRepo.CreateProduc(product);
        return "Guardadox!";
    }


    public RespondsProductFindByID findById(int id){
        Product findProdu = producsRepo.findByID(id);
        RespondsProduct resp = converter.buildRespondsProduct(findProdu);
        return new RespondsProductFindByID(resp);
    }

    @Override
    public RespondsProductData LeerTodos() {
        List<Product> products = producsRepo.LeerTodos();
        List<RespondsProduct> resp = converter.buildList(products);
        return new RespondsProductData(resp);
    }

    @Override
    public String ModProduc(int id, RequestsProduct request) {
        producsRepo.ModProduc(id, request);
        return "Actualizado GODmente";
    }

    @Override
    public String DeleteProd(int id) {
        return producsRepo.DeleteProd(id);
    }

}
