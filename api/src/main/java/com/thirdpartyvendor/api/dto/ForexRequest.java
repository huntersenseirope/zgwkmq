// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.math.BigDecimal;

public record ForexRequest(
    String fromCurrency,
    String toCurrency,
    BigDecimal amount
) {
}
