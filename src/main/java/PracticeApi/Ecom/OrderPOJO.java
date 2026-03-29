package PracticeApi.Ecom;

import java.util.List;

public class OrderPOJO {

    private List<OrderDetailsPOJO> orders;

    public List<OrderDetailsPOJO> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderDetailsPOJO> orders) {
        this.orders = orders;
    }
}
