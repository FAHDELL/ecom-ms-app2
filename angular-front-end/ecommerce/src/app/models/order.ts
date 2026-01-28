import { Customer } from "./customer";
import { ProductItem } from "./product-item";

export enum OrderStatus {
  CREATED = 'CREATED',
  PENDING = 'PENDING',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED'
}

export interface Order {
  id: number;
  createdAt: Date;
  status: OrderStatus;
  customerId: number;
  customer?: Customer;
  productItems: ProductItem[];
}