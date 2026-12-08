// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.error;

import java.time.Instant;

public record ApiErrorResponse(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path
) {}