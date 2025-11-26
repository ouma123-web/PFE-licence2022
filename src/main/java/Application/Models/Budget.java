package Application.Models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "Budgets")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Budget {

    @Id
    private String id;
    private LocalDate dateBudget;
    private long qteBudget;
    private long mntGeneral;

    @DBRef
    private Article article;

    @DBRef
    private Fournisseur fournisseur;


    public Budget(LocalDate dateBudget, long qteBudget, long mntGeneral, Article article, Fournisseur fournisseur) {
        this.dateBudget = dateBudget;
        this.qteBudget = qteBudget;
        this.mntGeneral = mntGeneral;
        this.article = article;
        this.fournisseur = fournisseur;

    }
}
