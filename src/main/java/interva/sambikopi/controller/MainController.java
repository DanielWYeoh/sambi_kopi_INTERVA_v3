package interva.sambikopi.controller;

import interva.sambikopi.App;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {

    @FXML private StackPane baristaContentPane;
    @FXML private StackPane cashierContentPane;

    @FXML private Button baristaMenuButton;
    @FXML private Button baristaMenuListButton;
    @FXML private Button baristaOrdersButton;

    @FXML private Button cashierMenuButton;
    @FXML private Button cashierOrdersButton;
    @FXML private Button cashierReportButton;

    @FXML private Label baristaStatusLabel;
    @FXML private Label cashierStatusLabel;

    private static final String ACTIVE_BUTTON = "-fx-background-color:#C96B43; -fx-text-fill:white; -fx-font-weight:bold; -fx-background-radius:10; -fx-font-size:14px;";
    private static final String INACTIVE_BUTTON = "-fx-background-color:transparent; -fx-text-fill:#D8C8BC; -fx-font-size:14px;";

    @FXML
    private void initialize() {
        showBaristaMenu();
        showCashierMenu();
    }

    @FXML
    private void showBaristaMenu() {
        loadInto(baristaContentPane, "menu");
        setBaristaActive(baristaMenuButton);
        baristaStatusLabel.setText("Barista Menu");
    }

    @FXML
    private void showBaristaMenuList() {
        loadInto(baristaContentPane, "menu_list");
        setBaristaActive(baristaMenuListButton);
        baristaStatusLabel.setText("Barista Menu List");
    }

    @FXML
    private void showBaristaOrders() {
        loadInto(baristaContentPane, "orders");
        setBaristaActive(baristaOrdersButton);
        baristaStatusLabel.setText("Barista Orders");
    }

    @FXML
    private void showCashierMenu() {
        loadInto(cashierContentPane, "cashier_menu");
        setCashierActive(cashierMenuButton);
        cashierStatusLabel.setText("Cashier Menu");
    }

    @FXML
    private void showCashierOrders() {
        loadInto(cashierContentPane, "cashier_orders");
        setCashierActive(cashierOrdersButton);
        cashierStatusLabel.setText("Cashier Orders");
    }

    @FXML
    private void showCashierReport() {
        loadInto(cashierContentPane, "cashier_report");
        setCashierActive(cashierReportButton);
        cashierStatusLabel.setText("Cashier Report");
    }

    private void loadInto(StackPane targetPane, String fxmlName) {
        try {
            Parent content = App.loadFXML(fxmlName);
            targetPane.getChildren().setAll(content);
        } catch (IOException e) {
            Label errorLabel = new Label("Could not load page: " + fxmlName + "\n" + e.getMessage());
            errorLabel.setStyle("-fx-text-fill:#B04A34; -fx-font-weight:bold;");
            targetPane.getChildren().setAll(errorLabel);
        }
    }

    private void setBaristaActive(Button activeButton) {
        baristaMenuButton.setStyle(INACTIVE_BUTTON);
        baristaMenuListButton.setStyle(INACTIVE_BUTTON);
        baristaOrdersButton.setStyle(INACTIVE_BUTTON);
        activeButton.setStyle(ACTIVE_BUTTON);
    }

    private void setCashierActive(Button activeButton) {
        cashierMenuButton.setStyle(INACTIVE_BUTTON);
        cashierOrdersButton.setStyle(INACTIVE_BUTTON);
        cashierReportButton.setStyle(INACTIVE_BUTTON);
        activeButton.setStyle(ACTIVE_BUTTON);
    }
}
