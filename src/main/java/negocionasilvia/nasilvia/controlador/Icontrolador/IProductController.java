package negocionasilvia.nasilvia.controlador.Icontrolador;

import jakarta.validation.Valid;
import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;
import negocionasilvia.nasilvia.models.responds.RespondsProductData;
import negocionasilvia.nasilvia.models.responds.RespondsProductFindByID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

public interface IProductController {
    public ResponseEntity<String> create(@RequestBody Product product);
    public ResponseEntity<RespondsProductFindByID> find(@PathVariable int id);
    public ResponseEntity<?> ModProduc(@PathVariable int id, @Valid @RequestBody RequestsProduct request);
    public ResponseEntity<?> DeleteProd(int id);
    public ResponseEntity<?> DeleteConQueryParamProd(int id);
    public ResponseEntity<RespondsProductData> LeerTodos ();

}
