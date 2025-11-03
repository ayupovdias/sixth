package kz.dias.aiupov.de.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.GenerationType;
import lombok.Data;
@Entity

@Data
public class ApplicationRequest {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(length=100)
    private String userName;

    @Column(length=100)
    private String courseName;

    @Column(length=500)
    private String comment;

    @Column(length=25)
    private String phone;

    private boolean handled;
}
