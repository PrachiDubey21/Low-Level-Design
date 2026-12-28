package FoodDeliveryApp.factories;

import java.util.List;
import FoodDeliveryApp.models.*;
import FoodDeliveryApp.strategies.*;

public interface OrderFactory {
    Order createOrder(User user, Cart cart, Restaurant restaurant, List<MenuItem> menuItems,
                      PaymentStrategy paymentStrategy, double totalCost, String orderType);
}
