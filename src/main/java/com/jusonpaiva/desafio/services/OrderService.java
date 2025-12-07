package com.jusonpaiva.desafio.services;

import com.jusonpaiva.desafio.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;


    public double total(Order order){

        double desconto = order.getBasic() * (order.getDiscount() / 100.0);
        double valorComDesconto = order.getBasic() - desconto;

        return valorComDesconto + shippingService.shipment(order);
    }
}
