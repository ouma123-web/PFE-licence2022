package Application.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Fournisseurs")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Fournisseur {

    @Id
    private String id;

    private String nomFournisseur;

    private String adresseFournisseur;

    private String emailFournisseur;

    private String matriculeFournisseur;

    private String categoriesFournisseur;

    private long fax;

    private String paysFournisseur;

    private String devise;

    @DBRef
    private ElementFacturation elementFacturation;

    @DBRef
    private Taxe taxe;


    public Fournisseur(String nomFournisseur, String adresseFournisseur, String emailFournisseur, String matriculeFournisseur, String categoriesFournisseur, long fax, String paysFournisseur, String devise, ElementFacturation elementFacturation, Taxe taxe) {
        this.nomFournisseur = nomFournisseur;
        this.adresseFournisseur = adresseFournisseur;
        this.emailFournisseur = emailFournisseur;
        this.matriculeFournisseur = matriculeFournisseur;
        this.categoriesFournisseur = categoriesFournisseur;
        this.fax = fax;
        this.paysFournisseur = paysFournisseur;
        this.devise = devise;
        this.elementFacturation = elementFacturation;
        this.taxe = taxe;
    }
}
