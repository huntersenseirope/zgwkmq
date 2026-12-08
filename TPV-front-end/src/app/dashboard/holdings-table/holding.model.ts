// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
export interface Holding {
    ticker: string;
    numShares: number;
    userId: number;
    security: string;
    assetType: string;
    currency: string;
    // Market data (fetched from MarketApiService)
    lastPrice?: number;
    companyName?: string;
    type?: string;
    price?: number;
    change?: number;
    changePercent?: number;
    // Calculated fields
    marketValue?: number;
    costBasis?: number;
    realizedGainLoss?: number;
    unrealizedGainLoss?: number;
    gainLoss?: number;
    gainLossPercent?: number;
    dailyChangePercent?: number;
    totalChange?: number;
    dailyChange?: number;
}