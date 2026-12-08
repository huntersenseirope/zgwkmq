// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
export interface CashTransactionResponse {
  transactionId: number;
  currencyCode: string;
  type: 'DEPOSIT' | 'WITHDRAW';
  amount: number;
  createdAt: string;
}
