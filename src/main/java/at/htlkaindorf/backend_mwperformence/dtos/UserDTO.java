package at.htlkaindorf.backend_mwperformence.dtos;

import at.htlkaindorf.backend_mwperformence.entites.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Project: backend_MWPerformence
 * Created by: Dominik Ranegger
 * Date: 02.04.2026
 * Time: 23:03
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String firstName;
    private String lastName;
    @Email(regexp = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]{2,}$", message = "Bitte eine gültige E-Mail-Adresse eingeben.")
    @Size(max = 150, message = "Die E-Mail-Adresse ist zu lang.")
    private String email;
    private String phone;
    private String street;
    private String houseNumber;
    private String zip;
    private String city;
    private Role role;
    private LocalDateTime createdAt;
}