package joaoMedeir0s.Dialect.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "user") 
public class User {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    @NotBlank 
    @Column(name = "nome", nullable = false)
    private String name;

    @Email 
    @NotBlank 
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank 
    @JsonIgnore 
    @Column(name = "password", nullable = false)
    private String password;


}
