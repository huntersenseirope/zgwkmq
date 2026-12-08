// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-auth-layout',
  standalone: true,
  imports: [RouterOutlet],
  template: '<router-outlet></router-outlet>',
  styleUrl: './auth-layout.scss',
})
export class AuthLayoutComponent {}
