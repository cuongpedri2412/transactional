package com.example.shop_project.service;

import com.example.shop_project.dto.OrderDTO;
import com.example.shop_project.entity.Customer;
import com.example.shop_project.entity.OrderItem;
import com.example.shop_project.entity.Orders;
import com.example.shop_project.entity.Product;
import com.example.shop_project.repository.CustomerRepository;
import com.example.shop_project.repository.OrderItemRepository;
import com.example.shop_project.repository.OrdersRepository;
import com.example.shop_project.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderItemRepository orderitemRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final OrdersRepository ordersRepo;

    public List<OrderDTO> getN1(){
        List<OrderItem> list = orderitemRepo.findAll();
        List<OrderDTO> result = new ArrayList<>();
        for (OrderItem oi : list) {

            Orders order = ordersRepo.findById(oi.getOrderId()).orElse(null);
            Customer c = customerRepo.findById(order.getCustomerId()).orElse(null);
            Product p = productRepo.findById(oi.getProductId()).orElse(null);

            result.add(new OrderDTO(
                    c.getName(),
                    p.getName(),
                    oi.getQuantity()
            ));
        }
        return result;

    }
    public List<OrderDTO> getDTO(){
        return orderitemRepo.getAllDTO();
    }
    @Transactional
    public void createOrder(Long customerId, Long productId, int quantity) {

        Customer c = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Không có customer"));

        Product p = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Không có product"));

        if (p.getStock() < quantity) {
            throw new RuntimeException("Hết hàng → rollback");
        }

        Orders order = new Orders();
        order.setCustomerId(customerId);
        ordersRepo.save(order);

        p.setStock(p.getStock() - quantity);
        productRepo.save(p);

        if (quantity > 5) {
            throw new RuntimeException("Lỗi → rollback");
        }

        OrderItem item = new OrderItem();
        item.setOrderId(order.getId());
        item.setProductId(productId);
        item.setQuantity(quantity);
        orderitemRepo.save(item);
    }

}
