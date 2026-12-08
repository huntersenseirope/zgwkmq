// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
export interface UserContext {
    userId: number;
    firstName: string;
    lastName: string;
    phoneNumber: string;
    dateOfBirth: Date;
    email: string;
    role: 'USER' | 'ADMIN' | 'ANALYST';
}