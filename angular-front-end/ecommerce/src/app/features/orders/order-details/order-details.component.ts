import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatChipsModule } from '@angular/material/chips';
import { MatTableModule } from '@angular/material/table';
import { MatDividerModule } from '@angular/material/divider';
import { Order, OrderStatus } from '../../../models/order';
import { OrderServiceService } from '../../../services/order.service.service';

@Component({
  selector: 'app-order-details',
  standalone: true,
  imports: [CommonModule,
    RouterLink,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatChipsModule,
    MatTableModule,
    MatDividerModule],
  templateUrl: './order-details.component.html',
  styleUrl: './order-details.component.css'
})
export class OrderDetailsComponent implements OnInit {
  
  order: Order | null = null;
  loading = true;
  displayedColumns = ['product', 'price', 'quantity', 'discount', 'total'];

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private orderService: OrderServiceService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.loadOrder(id);
    }
  }

  loadOrder(id: number): void {
    this.orderService.getOrderById(id).subscribe({
      next: (data) => {
        this.order = data;
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading order:', error);
        this.loading = false;
      }
    });
  }

  calculateTotal(): number {
    if (!this.order || !this.order.productItems) return 0;
    return this.order.productItems.reduce((sum, item) => {
      return sum + (item.price * item.quantity * (1 - item.discount));
    }, 0);
  }

  getStatusLabel(status: OrderStatus): string {
    const labels: Record<OrderStatus, string> = {
      CREATED: 'Créée',
      PENDING: 'En attente',
      DELIVERED: 'Livrée',
      CANCELLED: 'Annulée'
    };
    return labels[status] || status;
  }

}
