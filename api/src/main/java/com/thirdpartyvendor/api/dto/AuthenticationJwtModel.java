// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.time.LocalDate;
import com.thirdpartyvendor.api.entity.AppUser.UserRole;

public record AuthenticationJwtModel(
    String firstName,
    String lastName,
    String phoneNumber,
    LocalDate dateOfBirth,
    String email,
    String jwtToken,
    Long userId,
    UserRole role
) {
    
}
