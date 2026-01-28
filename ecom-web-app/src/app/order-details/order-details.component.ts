import { CommonModule } from '@angular/common';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-order-details',
  standalone: true,
  imports: [HttpClientModule, CommonModule, RouterModule],
  templateUrl: './order-details.component.html',
  styleUrl: './order-details.component.css',
})
export class OrderDetailsComponent implements OnInit {
  Orderdetails: any;
  orderId?: number;

  constructor(
    private http: HttpClient,
    private router: Router,
    private route: ActivatedRoute,
  ) {
    this.orderId = route.snapshot.params['orderid'];
    //console.log(this.oorderId);
  }

  ngOnInit(): void {
    //console.log(this.customerId);
    this.http
      .get('http://localhost:9999/order-service/orders/' + this.orderId)
      .subscribe({
        next: (data) => {
          this.Orderdetails = data;
        },
        error: (err) => {
          console.log(err);
        },
      });
  }

  getOrderDetails(o: any) {
    this.router.navigateByUrl('/order-details/' + o.id);
  }
}
