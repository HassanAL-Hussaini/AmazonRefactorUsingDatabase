package com.example.amazonrefactorwithdatabase.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "role = 'Admin' or role = 'Customer' or role = 'Interester' or role = 'Wholesale buyer' or role = 'content creator'")
@Check(constraints = "account = 'public' or account = 'private'")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Username must not be empty")
    @Size(min = 6, message = "Username must be more than 5 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String username;

    @NotEmpty(message = "Password must not be empty")
    @Size(min = 7, message = "Password must be more than 6 characters")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
            message = "Password must contain both letters and digits")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "Email must not be empty")
    @Email(message = "Email must be valid")
    @Column(columnDefinition = "varchar(20) not null")
    private String email;

    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "^(Admin|Customer|Interester|Wholesale buyer|content creator)$", message = "Role must be either Admin, Customer, Interester, Wholesale buyer, content Creator")
    @Column(columnDefinition = "varchar(20) not null ")
    private String role;

    @NotNull(message = "Balance must not be null")
    @Positive(message = "Balance must be positive")
    @Column(columnDefinition = "double not null")
    private Double balance;

    @NotEmpty
    @Column(columnDefinition = "varchar(20)")
    private String preference;

    @NotEmpty
    @Pattern(regexp = "^(public|private)$", message = "account must be private or public")
    @Column(columnDefinition = "varchar(8)")
    private String account;

    @Column(columnDefinition = "boolean default false")
    private boolean isTakingTheContentCreatorGift = false;//الفائده منها اني اسوي تراك على اي كونتنت كرييتور بحيث ما ياخذ أكثر من هديه وحده

}
