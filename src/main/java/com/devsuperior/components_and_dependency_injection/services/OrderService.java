package com.devsuperior.components_and_dependency_injection.services;

import com.devsuperior.components_and_dependency_injection.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

  private final ShippingService shippingService;

  public OrderService(ShippingService shippingService) {
    this.shippingService = shippingService;
  }

  public double total(Order order) {
    if (order == null ){
      throw new NullPointerException("Order cannot is null");
    }

    double basic = order.getBasic();
    double discountPercentage = order.getDiscount() / 100;
    double basicWithDiscount = basic * (1 - discountPercentage);
    double shipping = shippingService.shipment(order);

    return basicWithDiscount + shipping;
  }
}
