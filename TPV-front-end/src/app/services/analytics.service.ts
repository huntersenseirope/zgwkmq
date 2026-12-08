// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment.local';
import { AnalyticsResponse } from '../dto/AnalyticsResponse';

@Injectable({
  providedIn: 'root'
})
export class AnalyticsService {
  constructor(private http: HttpClient) { }

  performAnalytics(options?: { startDate?: string; endDate?: string }) {
    const params: any = {};
    if (options?.startDate) {
      params.startDate = options.startDate;
    }
    if (options?.endDate) {
      params.endDate = options.endDate;
    }
    return this.http.get<AnalyticsResponse>(`${environment.analyticsBaseUrl}/analytics`, { params, withCredentials: true });
  }

}