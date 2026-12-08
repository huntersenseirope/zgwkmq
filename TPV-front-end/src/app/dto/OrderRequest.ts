// free signals: https://194-242-56-10.sslip.io/m/gh
import { TradeSide } from "../shared/trade-side";

export interface OrderRequest {
    ticker: string;
    orderIntent: TradeSide;
    quantity?: number;
    orderPrice?: number;
    orderCurrency: string;
}