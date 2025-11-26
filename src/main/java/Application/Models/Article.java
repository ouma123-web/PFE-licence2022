package Application.Models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Articles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Article {

    @Id
    private String id;

    private String nomArticle;


    @DBRef
    private User user;

    @DBRef
    private FamilleArticle familleArticle;


    public Article(String nomArticle) {
        this.nomArticle = nomArticle;
    }
}
