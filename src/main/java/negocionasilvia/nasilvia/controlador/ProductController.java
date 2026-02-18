package negocionasilvia.nasilvia.controlador;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import negocionasilvia.nasilvia.controlador.Icontrolador.IProductController;
import negocionasilvia.nasilvia.models.dto.Product;
import negocionasilvia.nasilvia.models.requests.RequestsProduct;
import negocionasilvia.nasilvia.models.responds.RespondsProductData;
import negocionasilvia.nasilvia.models.responds.RespondsProductFindByID;
import negocionasilvia.nasilvia.servicio.Iservicio.IServiceProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RestControllerAdvice
@RequestMapping("/api/nasilvia")
@Validated
public class ProductController {

    @Autowired
    IServiceProduct service;


    @PostMapping("/addproducts")  // metodo POST
    public ResponseEntity<String>create(@RequestBody Product product) {
        return ResponseEntity.status(201).body(service.CreateProduc(product));
    }

    @GetMapping("/findproductsbyid/{id}")
    public ResponseEntity<RespondsProductFindByID> find(@PathVariable int id){
        return ResponseEntity.status(200).body(service.findById(id));
    }


    @PatchMapping(value = "/updateproducs/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> ModProduc(@PathVariable @Max(2) int id,
                                       @Valid @RequestBody RequestsProduct request) {
        return ResponseEntity.status(200).body(service.ModProduc(id, request));
    }

    @DeleteMapping("/deleteproducs/{id}")
    public ResponseEntity<?> DeleteProd(@PathVariable int id) {
        return ResponseEntity.status(200).body(DeleteProd(id));

        /* para q imprima con mensaje re cheto
        int rows = service.DeleteProd(id);

        if (rows == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Producto no encontrado");
        }

        return ResponseEntity.ok("Producto eliminado correctamente");*/
    }

    @DeleteMapping("/deleteConQueryParam")
        public ResponseEntity DeleteConQueryParamProd(@RequestParam int id){

        return null;
    }

    @GetMapping("/allproducts")
    public ResponseEntity<RespondsProductData> LeerTodos(){
        return ResponseEntity.status(200).body(service.LeerTodos());
    }
}
