import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [HttpClientModule, CommonModule],
  templateUrl: './customers.component.html',
  styleUrl: './customers.component.css',
})
export class CustomersComponent implements OnInit {
  customer: any;
  constructor(
    private http: HttpClient,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.http
      .get('http://localhost:9999/customer-service/customers')
      .subscribe({
        next: (data) => {
          this.customer = data;
        },
        error: (err) => {
          console.log(err);
        },
      });
  }

  getOrders(c: any) {
    this.router.navigateByUrl('/orders/' + c.id);
  }
}
