package Application.Models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "demandeAchat")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DemandeAchat {

    @Id
    private String id;

    @NotNull
    private String numDA;

    @NotNull
    private LocalDate dateDA;

    @NotNull
    private String etat;

    @DBRef
    private Fournisseur fournisseur;

    @DBRef     @JsonIgnore
    private List<DemandeAchatCorps> demandeAchatCorpsList;

    @DBRef
    private User user;

    @DBRef
    private  BonCommande bonCommande;


    public DemandeAchat(String numDA, LocalDate dateDA, Fournisseur fournisseur, List<DemandeAchatCorps> demandeAchatCorpsList) {
        this.numDA = numDA;
        this.dateDA = dateDA;
        this.fournisseur = fournisseur;
        this.demandeAchatCorpsList = demandeAchatCorpsList;
    }
}
