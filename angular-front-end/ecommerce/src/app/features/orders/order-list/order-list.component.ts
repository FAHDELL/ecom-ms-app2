import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatChipsModule } from '@angular/material/chips';
import { MatBadgeModule } from '@angular/material/badge';
import { Order, OrderStatus } from '../../../models/order';
import { OrderServiceService } from '../../../services/order.service.service';

@Component({
  selector: 'app-order-list',
  standalone: true,
  imports: [CommonModule,
    RouterLink,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatChipsModule,
    MatBadgeModule],
  templateUrl: './order-list.component.html',
  styleUrl: './order-list.component.css'
})
export class OrderListComponent implements OnInit {

   orders: Order[] = [];
  loading = true;

  constructor(private orderService: OrderServiceService) {}

  ngOnInit(): void {
    this.loadOrders();
  }

  loadOrders(): void {
    this.orderService.getAllOrders().subscribe({
      next: (data) => {
        this.orders = data;
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading orders:', error);
        this.loading = false;
      }
    });
  }

  getOrdersByStatus(status: string): Order[] {
    return this.orders.filter(order => order.status === status);
  }

  calculateTotal(order: Order): number {
    if (!order.productItems) return 0;
    return order.productItems.reduce((sum, item) => {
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

  getStatusIcon(status: OrderStatus): string {
    const icons: Record<OrderStatus, string> = {
      CREATED: 'add_circle',
      PENDING: 'schedule',
      DELIVERED: 'check_circle',
      CANCELLED: 'cancel'
    };
    return icons[status] || 'info';
  }

}
