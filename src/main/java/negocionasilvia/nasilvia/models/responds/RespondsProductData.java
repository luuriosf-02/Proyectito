package negocionasilvia.nasilvia.models.responds;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;

public class RespondsProductData implements Serializable {
    @JsonProperty("list_product")
    private List<RespondsProduct> listProduct;

    public RespondsProductData(List<RespondsProduct> listProduct) {
        this.listProduct = listProduct;
    }

    public RespondsProductData(){

    }

    public List<RespondsProduct> getListProduct() {
        return listProduct;
    }

    public void setListProduct(List<RespondsProduct> listProduct) {

        this.listProduct = listProduct;
    }
}
