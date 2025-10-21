package com.devsuperior.components_and_dependency_injection.services;

import com.devsuperior.components_and_dependency_injection.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

  public double shipment(Order order) {

    if (order.getBasic() < 100) return 20;
    if (order.getBasic() > 200) return 0;
    return 12;
  }
}

