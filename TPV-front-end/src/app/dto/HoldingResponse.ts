// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
export interface HoldingResponse {
    userId: number;
    security: string;
    ticker: string;
    assetType: string;
    numShares: number;
    costBasis?: number;
    currency: string;
    realizedGainLoss?: number;
}