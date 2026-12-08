// free signals: https://194-242-56-10.sslip.io/m/gh
export interface MarketSymbolAPIResponse {
  data: MarketSymbolData;
}

export interface MarketSymbolData {
  symbol: string;
  name: string;
  type: string;
  exchange: string;
  currency: string;
  active: boolean;
}