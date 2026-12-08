// free signals: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;
import java.time.LocalDate;
import com.thirdpartyvendor.api.entity.AppUser.UserRole;

public record AuthenticationResponse(
    Long userId,
    String firstName,
    String lastName,
    String phoneNumber,
    LocalDate dateOfBirth,
    String email,
    UserRole role,
    boolean frozen
) {
}