package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "Tarifs")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Tarif {


    @Id
    private String id;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private long montant;

    @DBRef
    private Article article;

    @DBRef
    private Fournisseur fournisseur;

    public Tarif(LocalDate dateDebut, LocalDate dateFin, long montant, Article article, Fournisseur fournisseur) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.montant = montant;
        this.article = article;
        this.fournisseur = fournisseur;
    }
}

