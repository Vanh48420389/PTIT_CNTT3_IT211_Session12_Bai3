package org.example.it211_session12_bai3.service;

import org.example.it211_session12_bai3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    private Order sampleOrder;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        sampleOrder = new Order(null, "Nguyen Van A", "Laptop", 1, 1500.0);
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        orderService.addOrder(sampleOrder);
        List<Order> orders = orderService.getAllOrders();

        assertFalse(orders.isEmpty());
        assertEquals(1, orders.size());
    }

    @Test
    void getOrderById_Found() {
        Order savedOrder = orderService.addOrder(sampleOrder);
        Order foundOrder = orderService.getOrderById(savedOrder.getId());

        assertNotNull(foundOrder);
        assertEquals(savedOrder.getId(), foundOrder.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(999L);
        });

        assertTrue(exception.getMessage().contains("Không tìm thấy Order"));
    }

    @Test
    void addOrder_Success() {
        Order savedOrder = orderService.addOrder(sampleOrder);

        assertNotNull(savedOrder.getId()); // ID phải được tự sinh
        assertEquals(1L, savedOrder.getId());
        assertEquals(1, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order savedOrder = orderService.addOrder(sampleOrder);

        Order updateInfo = new Order(null, "Tran B", "Mouse", 2, 50.0);
        Order updatedOrder = orderService.updateOrder(savedOrder.getId(), updateInfo);

        assertEquals("Tran B", updatedOrder.getCustomerName());
        assertEquals("Mouse", updatedOrder.getProduct());
    }

    @Test
    void deleteOrder_RemovesElement() {
        Order savedOrder = orderService.addOrder(sampleOrder);
        assertEquals(1, orderService.getAllOrders().size());

        orderService.deleteOrder(savedOrder.getId());

        assertEquals(0, orderService.getAllOrders().size()); // Size giảm 1
    }
}