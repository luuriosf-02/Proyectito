package negocionasilvia.nasilvia.models.responds;


import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter

public class RespondsProduct implements Serializable {
    private int id;
    private String name;
    private double prize;

    public String getName(String name) {
        return this.name;
    }

    public double getPrize(double prize) {
        return this.prize;
    }

    public int getId(int id) { return this.id; }

    @Override
    public String toString() {
        return "RespondsProduct{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", prize=" + prize +
                '}';
    }
}
