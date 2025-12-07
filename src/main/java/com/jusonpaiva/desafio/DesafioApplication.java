package com.jusonpaiva.desafio;

import com.jusonpaiva.desafio.entities.Order;
import com.jusonpaiva.desafio.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

	public static void main(String[] args) {
        SpringApplication.run(DesafioApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
//        Order order = new Order(1034, 150.0, 20.0);
//        Order order = new Order(2282, 800.0, 10.0);
        Order order = new Order(1309, 95.90, 0.0);
        System.out.println("Pedido código: " + order.getCode());
        System.out.println("Valor total: " + orderService.total(order));
    }
}
