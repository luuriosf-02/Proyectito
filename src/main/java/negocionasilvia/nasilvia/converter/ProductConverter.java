package negocionasilvia.nasilvia.converter;

import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.responds.RespondsProduct;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductConverter {
    public List<RespondsProduct> buildList(List<Product>converter){
        // recorre la lista converter y pasa esos objetos a RespondsProduct
        List<RespondsProduct> responseList = new ArrayList<>();

        for(Product product : converter){
            RespondsProduct resp = new RespondsProduct();  // resp se llama la variable de tipo RespondsProduct
            resp.setId(product.getId());
            resp.setName(product.getName());
            resp.setPrize(product.getPrize());
            responseList.add(resp);
        }
        return responseList;
    }

public RespondsProduct buildRespondsProduct(Product product){  //para el findById
        /*public Product findID(){*/
        RespondsProduct respProduct = new RespondsProduct();
        respProduct.setId(product.getId());
        respProduct.setName(product.getName());
        respProduct.setPrize(product.getPrize());
        return respProduct;
    }
}
