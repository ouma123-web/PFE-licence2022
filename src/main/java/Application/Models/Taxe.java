package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Taxes")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Taxe {

    @Id
    private String id;

    private long taux;

    public Taxe (long taux) {
        this.taux = taux;
    }
}
