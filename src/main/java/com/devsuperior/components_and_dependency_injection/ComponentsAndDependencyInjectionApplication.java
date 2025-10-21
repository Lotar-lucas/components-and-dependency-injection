package com.devsuperior.components_and_dependency_injection;

import com.devsuperior.components_and_dependency_injection.entities.Order;
import com.devsuperior.components_and_dependency_injection.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.devsuperior.components_and_dependency_injection"})
public class ComponentsAndDependencyInjectionApplication implements CommandLineRunner {

  private final OrderService orderService;

  public ComponentsAndDependencyInjectionApplication(OrderService orderService) {
    this.orderService = orderService;
  }

  public static void main(String[] args)  {
		SpringApplication.run(ComponentsAndDependencyInjectionApplication.class, args);
	}

  @Override
  public void run(String... args) throws Exception {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o código do pedido: ");
    Integer id = Integer.valueOf(scanner.nextLine());

    System.out.println("Digite o valor básico do pedido: ");
    double basic = scanner.nextDouble();

    System.out.println("Digite o valor do desconto: ");
    double discount = scanner.nextDouble();

    Order order = new Order(id, basic, discount);
    double total = orderService.total(order);

    System.out.println("Pedido código " + order.getId());
    System.out.printf("Valor total: R$ %.2f%n", total);
  }
}