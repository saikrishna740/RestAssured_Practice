package rest.api.POJO;

import org.junit.jupiter.api.Order;

import java.util.List;

public class Orders {
    public List<orederDetails> getOrders() {
        return orders;
    }

    public void setOrders(List<orederDetails> orders) {
        this.orders = orders;
    }

    private List<orederDetails> orders;
}
