package cl.tienda.pasteleria.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record UsuarioRequest(
        @NotBlank @Size(min = 7, max = 9) String run,
        @NotBlank @Size(max = 50) String nombre,
        @NotBlank @Size(max = 100) String apellidos,
        @NotBlank @Email @Size(max = 100)
        @Pattern(regexp = "^[^@\\s]+@(duoc\\.cl|profesor\\.duoc\\.cl|gmail\\.com)$",
                message = "Solo se permiten correos @duoc.cl, @profesor.duoc.cl o @gmail.com")
        String email,
        String password,
        LocalDate fechaNacimiento,
        String region,
        String comuna,
        @NotBlank @Size(max = 300) String direccion,
        String rol
) {
}
