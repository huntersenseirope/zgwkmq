// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.thirdpartyvendor.api.error;

public final class WatchlistExceptions {

	private WatchlistExceptions() {
	}

	public static class WatchlistLimitException extends RuntimeException {

		public WatchlistLimitException() {
			super("Watchlist limited at 25 entries");
		}
	}
}