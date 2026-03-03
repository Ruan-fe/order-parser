package UnitTest;

import com.picpay.domain.model.Order;
import com.picpay.domain.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderUnitTest {

    @Test
    void should_calculate_order_total_correctly() {

        Order order = new Order(1L, "2021-01-01");

        order.addProduct(new Product(1L, new BigDecimal("100.00")));
        order.addProduct(new Product(2L, new BigDecimal("50.50")));

        assertEquals(new BigDecimal("150.50"), order.getTotal());
    }
}
