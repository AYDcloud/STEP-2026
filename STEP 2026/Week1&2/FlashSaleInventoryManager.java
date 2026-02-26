import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FlashSaleInventoryManager {
    private final ConcurrentHashMap<String, AtomicInteger> stockMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ConcurrentLinkedQueue<Long>> waitingList = new ConcurrentHashMap<>();

    public void addProduct(String productId, int stock) {
        stockMap.put(productId, new AtomicInteger(stock));
        waitingList.put(productId, new ConcurrentLinkedQueue<>());
    }

    public int checkStock(String productId) {
        return stockMap.getOrDefault(productId, new AtomicInteger(0)).get();
    }

    public String purchaseItem(String productId, long userId) {
        AtomicInteger stock = stockMap.get(productId);
        if (stock != null && stock.getAndDecrement() > 0) {
            return "Success";
        } else {
            waitingList.get(productId).add(userId);
            return "Added to waiting list";
        }
    }
}
