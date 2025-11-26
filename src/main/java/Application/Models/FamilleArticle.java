package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "FamilleArticles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FamilleArticle {

    @Id
    private String id;

    private String nom;
    private String type;

    public FamilleArticle(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

}
