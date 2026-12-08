// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
export interface CashTransactionRequest {
  currencyCode: string;
  type: 'DEPOSIT' | 'WITHDRAW';
  amount: number;
}