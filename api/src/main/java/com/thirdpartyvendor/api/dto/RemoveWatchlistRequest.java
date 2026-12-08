// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.dto;

import java.util.List;

public record RemoveWatchlistRequest(List<String> tickers) {
}