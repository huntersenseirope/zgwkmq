// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.math.BigDecimal;
import com.thirdpartyvendor.api.entity.Order.OrderIntent;

public record CreateOrderRequest(
    String ticker,
    OrderIntent orderIntent,
    BigDecimal quantity,
    BigDecimal orderPrice,
    String orderCurrency
) {}
