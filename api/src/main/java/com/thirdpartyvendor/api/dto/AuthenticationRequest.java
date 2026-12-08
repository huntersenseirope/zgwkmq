// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

public record AuthenticationRequest(
    String email,
    String password
) {
}