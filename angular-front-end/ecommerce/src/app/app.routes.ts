import { Routes } from '@angular/router';
import { HomeComponent } from './features/home/home/home.component';
import { CustomerListComponent } from './features/customers/customer-list/customer-list.component';
import { ProductListComponent } from './features/products/product-list/product-list.component';
import { OrderListComponent } from './features/orders/order-list/order-list.component';

export const routes: Routes = [
  { path: '', redirectTo: '/home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent },
  { path: 'customers', component: CustomerListComponent },
  { path: 'products', component: ProductListComponent },
  { path: 'orders', component: OrderListComponent },
  { path: '**', redirectTo: '/home' },
];
