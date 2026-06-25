package managers;

import models.Order;

import java.util.LinkedList;
import java.util.Queue;

public class TradingEngine {

    Queue<Order> orderQueue = new LinkedList<>();

    public void placeOrder(Order order) {

        orderQueue.add(order);

        System.out.println("Order Added Successfully");
    }

    public void processOrders() {

        if (orderQueue.isEmpty()) {
            System.out.println("No Orders To Process");
            return;
        }

        while (!orderQueue.isEmpty()) {

            Order order = orderQueue.poll();

            System.out.println("Processing Order:");
            System.out.println(order);
        }
    }
}