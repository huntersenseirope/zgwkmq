// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.math.BigDecimal;

public record HoldingResponse (
    Long userId,
    String security,
    String ticker,
    String assetType,
    BigDecimal numShares,
    BigDecimal costBasis,
    BigDecimal realizedGainLoss
) {}