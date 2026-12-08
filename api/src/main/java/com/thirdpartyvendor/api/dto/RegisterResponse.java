// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import com.thirdpartyvendor.api.entity.AppUser.UserRole;

public record RegisterResponse(
		Long userId,
		String firstName,
		String lastName,
		String email,
		UserRole userRole) {
}