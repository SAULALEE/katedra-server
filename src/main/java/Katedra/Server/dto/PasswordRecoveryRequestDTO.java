package Katedra.Server.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * @param portal optional hint of the site the request came from ("alumnos"). It only picks which
 *               reset page the emailed link opens; it never changes which account is recovered.
 */
public record PasswordRecoveryRequestDTO(
        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electrónico no es válido")
        @Size(max = 255)
        String email,

        @Pattern(regexp = "alumnos", message = "El portal no es válido")
        String portal
) {
}
