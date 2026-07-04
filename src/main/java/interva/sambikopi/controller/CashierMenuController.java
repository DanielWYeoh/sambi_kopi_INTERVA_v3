package interva.sambikopi.controller;

import interva.sambikopi.model.OrderItem;
import interva.sambikopi.model.SambiKopiDataStore;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class CashierMenuController {

    @FXML private Button allFilterButton;
    @FXML private Button kopiFilterButton;
    @FXML private Button coffeeFilterButton;
    @FXML private Button nonCoffeeFilterButton;
    @FXML private Button pastryFilterButton;

    @FXML private VBox kopiMilkCard;
    @FXML private VBox americanoCard;
    @FXML private VBox matchaCard;
    @FXML private VBox croissantCard;
    @FXML private VBox cappuccinoCard;
    @FXML private VBox lemonTeaCard;

    @FXML private Button cashButton;
    @FXML private Button cardButton;
    @FXML private Button qrisButton;

    @FXML private TextField customerNameField;
    @FXML private Label orderIdLabel;
    @FXML private Label orderDateLabel;
    @FXML private Label orderTimeLabel;
    @FXML private Label cashierNameLabel;
    @FXML private Label paymentMethodLabel;
    @FXML private Label subtotalLabel;
    @FXML private Label taxLabel;
    @FXML private Label totalLabel;
    @FXML private Label cashierStatusLabel;
    @FXML private VBox receiptItemsBox;

    @FXML private VBox confirmationOverlay;
    @FXML private Label confirmationCustomerLabel;
    @FXML private Label confirmationOrderIdLabel;
    @FXML private Label confirmationDateLabel;
    @FXML private Label confirmationCashierLabel;
    @FXML private Label confirmationTotalLabel;

    private final Map<String, OrderLine> currentOrder = new LinkedHashMap<>();
    private String paymentMethod = "Card";
    private int displayedOrderNumber = 231;

    @FXML
    private void initialize() {
        resetOrderInfo();
        setPaymentMethod("Card");
        showCards("All");
        updateReceipt();
        setStatus("Cashier Menu ready. Add menu items to create a customer order.", false);
    }

    @FXML private void handleAddKopiMilk() { addItem("Kopi Milk Gula Aren", 18000); }
    @FXML private void handleAddAmericano() { addItem("Americano", 15000); }
    @FXML private void handleAddMatcha() { addItem("Matcha Latte", 22000); }
    @FXML private void handleAddCroissant() { addItem("Almond Croissant", 25000); }
    @FXML private void handleAddCappuccino() { addItem("Cappuccino", 21000); }
    @FXML private void handleAddLemonTea() { addItem("Lemon Tea", 16000); }

    @FXML private void handleAllFilter() { selectFilter(allFilterButton, "All", "Showing all menu items."); }
    @FXML private void handleKopiFilter() { selectFilter(kopiFilterButton, "Kopi", "Filter selected: Kopi."); }
    @FXML private void handleCoffeeFilter() { selectFilter(coffeeFilterButton, "Coffee", "Filter selected: Coffee."); }
    @FXML private void handleNonCoffeeFilter() { selectFilter(nonCoffeeFilterButton, "Non-Coffee", "Filter selected: Non-Coffee."); }
    @FXML private void handlePastryFilter() { selectFilter(pastryFilterButton, "Pastry", "Filter selected: Pastry."); }

    @FXML private void handlePaymentCash() { setPaymentMethod("Cash"); }
    @FXML private void handlePaymentCard() { setPaymentMethod("Card"); }
    @FXML private void handlePaymentQris() { setPaymentMethod("QRIS"); }

    @FXML
    private void handleReceivePayment() {
        String customerName = customerNameField.getText().trim();

        if (customerName.isEmpty()) {
            setStatus("Customer name is required before receiving payment.", true);
            customerNameField.requestFocus();
            return;
        }

        if (currentOrder.isEmpty()) {
            setStatus("Add at least one menu item before receiving payment.", true);
            return;
        }

        String summary = currentOrder.values().stream()
                .map(line -> line.quantity + "x " + line.name)
                .collect(Collectors.joining(", "));

        int total = calculateTotal();
        OrderItem savedOrder = SambiKopiDataStore.createCashierOrder(customerName, summary, paymentMethod, total);

        confirmationCustomerLabel.setText(savedOrder.getCustomer());
        confirmationOrderIdLabel.setText(savedOrder.getOrderId());
        confirmationDateLabel.setText(orderDateLabel.getText() + ", " + orderTimeLabel.getText());
        confirmationCashierLabel.setText(cashierNameLabel.getText());
        confirmationTotalLabel.setText(SambiKopiDataStore.formatIdr(total));

        confirmationOverlay.setVisible(true);
        confirmationOverlay.setManaged(true);
        setStatus("Payment received. Order sent to Barista Orders page for " + customerName + ".", false);
    }

    @FXML
    private void handlePrintReceipt() {
        showInfo("Print Receipt", "Receipt printing is simulated for this prototype.");
    }

    @FXML
    private void handleNewOrder() {
        confirmationOverlay.setVisible(false);
        confirmationOverlay.setManaged(false);
        currentOrder.clear();
        customerNameField.clear();
        displayedOrderNumber++;
        resetOrderInfo();
        updateReceipt();
        setStatus("New cashier order started.", false);
    }

    private void addItem(String name, int price) {
        OrderLine line = currentOrder.get(name);
        if (line == null) {
            currentOrder.put(name, new OrderLine(name, price, 1));
        } else {
            line.quantity++;
        }
        updateReceipt();
        setStatus("Added: " + name, false);
    }

    private void updateReceipt() {
        receiptItemsBox.getChildren().clear();

        if (currentOrder.isEmpty()) {
            Label emptyLabel = new Label("No items added yet.");
            emptyLabel.setStyle("-fx-text-fill:#8A8178; -fx-font-size:13px;");
            receiptItemsBox.getChildren().add(emptyLabel);
        } else {
            for (OrderLine line : currentOrder.values()) {
                Label itemLabel = new Label(line.quantity + "  " + line.name + "     " + SambiKopiDataStore.formatIdr(line.getTotal()));
                itemLabel.setStyle("-fx-text-fill:#2D1B14; -fx-font-weight:bold; -fx-font-size:14px;");
                receiptItemsBox.getChildren().add(itemLabel);
            }
        }

        int subtotal = calculateSubtotal();
        int tax = calculateTax();
        int total = calculateTotal();

        subtotalLabel.setText(SambiKopiDataStore.formatIdr(subtotal));
        taxLabel.setText(SambiKopiDataStore.formatIdr(tax));
        totalLabel.setText(SambiKopiDataStore.formatIdr(total));
    }

    private int calculateSubtotal() {
        return currentOrder.values().stream().mapToInt(OrderLine::getTotal).sum();
    }

    private int calculateTax() {
        return (int) Math.round(calculateSubtotal() * 0.10);
    }

    private int calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }

    private void setPaymentMethod(String method) {
        paymentMethod = method;
        paymentMethodLabel.setText(method);

        String inactive = "-fx-background-color:white; -fx-border-color:#E5D8C8; -fx-text-fill:#6E655C; -fx-font-weight:bold; -fx-background-radius:8; -fx-border-radius:8;";
        String active = "-fx-background-color:white; -fx-border-color:#C96B43; -fx-border-width:2; -fx-text-fill:#2D1B14; -fx-font-weight:bold; -fx-background-radius:8; -fx-border-radius:8;";

        cashButton.setStyle(method.equals("Cash") ? active : inactive);
        cardButton.setStyle(method.equals("Card") ? active : inactive);
        qrisButton.setStyle(method.equals("QRIS") ? active : inactive);
    }

    private void selectFilter(Button activeButton, String category, String message) {
        String inactive = "-fx-background-color:white; -fx-text-fill:#6E655C; -fx-font-weight:bold; -fx-background-radius:18;";
        String active = "-fx-background-color:#C96B43; -fx-text-fill:white; -fx-font-weight:bold; -fx-background-radius:18;";
        allFilterButton.setStyle(inactive);
        kopiFilterButton.setStyle(inactive);
        coffeeFilterButton.setStyle(inactive);
        nonCoffeeFilterButton.setStyle(inactive);
        pastryFilterButton.setStyle(inactive);
        activeButton.setStyle(active);
        showCards(category);
        setStatus(message, false);
    }

    private void showCards(String category) {
        boolean showAll = category.equals("All");
        setCardVisible(kopiMilkCard, showAll || category.equals("Kopi"));
        setCardVisible(americanoCard, showAll || category.equals("Coffee"));
        setCardVisible(matchaCard, showAll || category.equals("Non-Coffee"));
        setCardVisible(croissantCard, showAll || category.equals("Pastry"));
        setCardVisible(cappuccinoCard, showAll || category.equals("Coffee"));
        setCardVisible(lemonTeaCard, showAll || category.equals("Non-Coffee"));
    }

    private void setCardVisible(VBox card, boolean visible) {
        card.setVisible(visible);
        card.setManaged(visible);
    }

    private void resetOrderInfo() {
        orderIdLabel.setText(String.format("#%04d", displayedOrderNumber));
        orderDateLabel.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
        orderTimeLabel.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a")));
        cashierNameLabel.setText("Nabila");
    }

    private void setStatus(String message, boolean error) {
        cashierStatusLabel.setText(message);
        cashierStatusLabel.setStyle(error
                ? "-fx-text-fill:#B04A34; -fx-font-weight:bold;"
                : "-fx-text-fill:#4F6448; -fx-font-weight:bold;");
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    private static class OrderLine {
        private final String name;
        private final int price;
        private int quantity;

        private OrderLine(String name, int price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        private int getTotal() {
            return price * quantity;
        }
    }
}
