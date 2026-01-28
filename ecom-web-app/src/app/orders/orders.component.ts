import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-orders',
  standalone: true,
  imports: [HttpClientModule, CommonModule],
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.css',
})
export class OrdersComponent implements OnInit {
  Orders: any;
  customerId?: number;
  constructor(
    private http: HttpClient,
    private router: Router,
    private route: ActivatedRoute,
  ) {
    this.customerId = route.snapshot.params['customerid'];
    console.log(this.customerId);
  }

  ngOnInit(): void {
    console.log(this.customerId);
    this.http
      .get('http://localhost:9999/order-service/by-customer/' + this.customerId)
      .subscribe({
        next: (data) => {
          this.Orders = data;
        },
        error: (err) => {
          console.log(err);
        },
      });
  }

  getOrderDetails(o: any) {

    this.router.navigateByUrl("/order-details/" +o.id)

  }
}
