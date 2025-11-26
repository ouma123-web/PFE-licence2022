package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ElementFacturation")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ElementFacturation {

        @Id
        private String id;

        private Long montant;

    public ElementFacturation( Long montant) {
        this.montant = montant;
    }
}
