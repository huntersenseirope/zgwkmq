// free signals: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.time.LocalDate;

public record RegisterRequest(
		String firstName,
		String lastName,
		String phoneNumber,
		LocalDate dateOfBirth,
		String email,
		String password) {
}