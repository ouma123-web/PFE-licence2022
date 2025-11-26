package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;

@Document(collection = "DemandeAchatCorps")
@NoArgsConstructor
@Getter
@Setter
public class DemandeAchatCorps {

    @Id
    private String id;

    @DBRef
    private Article articlee ;

    @NotNull
    private long qte;

    private long prix;

    @DBRef
    private DemandeAchat demandeAchat;


    public DemandeAchatCorps(Article articlee, long qte) {
        this.articlee = articlee;
        this.qte = qte;
    }
}
