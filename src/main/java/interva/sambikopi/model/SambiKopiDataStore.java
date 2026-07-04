package interva.sambikopi.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class SambiKopiDataStore {

    private static final NumberFormat IDR_FORMAT = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private static final ObservableList<CafeMenuItem> MENU_ITEMS = FXCollections.observableArrayList(
            new CafeMenuItem("Kopi Milk Gula Aren", "Kopi", "Rp 18.000", "Milk, Coffee, Palm Sugar", "Pending Approval"),
            new CafeMenuItem("Americano", "Coffee", "Rp 15.000", "Espresso, Water", "Approved"),
            new CafeMenuItem("Matcha Latte", "Non-Coffee", "Rp 22.000", "Matcha, Milk, Sugar", "Approved"),
            new CafeMenuItem("Almond Croissant", "Pastry", "Rp 25.000", "Flour, Butter, Almond", "Pending Approval")
    );

    private static final ObservableList<OrderItem> ORDERS = FXCollections.observableArrayList(
            new OrderItem("#0228", "Thomas Tejo", "1x Espresso Con Panna", "16 January 2028", "Complete", "Card", 28000),
            new OrderItem("#0229", "Miks Yermolay", "1x Milkshake Vanilla", "16 January 2028", "Assigned", "Cash", 32000),
            new OrderItem("#0230", "Neon Sylvon", "1x Mineral Water", "16 January 2028", "Waiting", "QRIS", 10000)
    );

    private static int generatedOrderCounter = 230;
    private static int baristaNotificationCount = 0;

    private SambiKopiDataStore() {}

    public static ObservableList<CafeMenuItem> getMenuItems() {
        return MENU_ITEMS;
    }

    public static ObservableList<OrderItem> getOrders() {
        return ORDERS;
    }

    public static OrderItem createCashierOrder(String customer, String productSummary, String paymentMethod, int totalAmount) {
        generatedOrderCounter++;
        String orderId = String.format("#%04d", generatedOrderCounter);
        String creationDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));
        OrderItem order = new OrderItem(orderId, customer, productSummary, creationDate, "Waiting", paymentMethod, totalAmount);
        ORDERS.add(order);
        baristaNotificationCount++;
        return order;
    }

    public static int consumeBaristaNotificationCount() {
        int count = baristaNotificationCount;
        baristaNotificationCount = 0;
        return count;
    }

    public static String formatIdr(int value) {
        return IDR_FORMAT.format(value).replace(",00", "");
    }

    public static int parseIdr(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return 0;
        }
        String digits = rawValue.replaceAll("[^0-9]", "");
        if (digits.isBlank()) {
            return 0;
        }
        return Integer.parseInt(digits);
    }
}
