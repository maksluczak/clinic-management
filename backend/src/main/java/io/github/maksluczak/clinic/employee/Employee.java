package io.github.maksluczak.clinic.employee;

import io.github.maksluczak.clinic.user.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    private String profileImageId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
