import { Product } from "./product";

export interface ProductItem {
  id: number;
  productId: number;
  product?: Product;
  price: number;
  quantity: number;
  discount: number;
}
