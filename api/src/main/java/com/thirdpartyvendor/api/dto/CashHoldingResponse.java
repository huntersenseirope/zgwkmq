// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.math.BigDecimal;

public record CashHoldingResponse(
    String currencyCode,
    BigDecimal balance,
    BigDecimal buyingPower
) {}
