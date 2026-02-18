package negocionasilvia.nasilvia.models.responds;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class RespondsProductFindByID implements Serializable {
    @JsonProperty("data")
    public RespondsProduct data;  //atributo

    public RespondsProductFindByID(RespondsProduct data) {
        this.data = data;
    }

    public RespondsProductFindByID() {
    }

}
