package Application.Models;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "Notification")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Notification {

    @Id
    private String id;

    private String utl1;

    private String utl2;

    private LocalDate dateSysteme;

    private LocalDate dateCreationDA;

    private String type;

    private String message;

    @DBRef
    private User user;

    @DBRef
    private DemandeAchat demandeAchat;

    public Notification(String utl1, String utl2, LocalDate dateSysteme, LocalDate dateCreationDA, String type, DemandeAchat demandeAchat, User user, String message) {
        this.utl1 = utl1;
        this.utl2 = utl2;
        this.dateSysteme = dateSysteme;
        this.dateCreationDA = dateCreationDA;
        this.type = type;
        this.message = message;
        this.demandeAchat = demandeAchat;
        this.user = user;
    }
}
