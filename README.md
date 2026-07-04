# Sambi Kopi POS

Sambi Kopi POS is a JavaFX desktop application for managing cafe operations. The application is divided into two role tabs: **Barista** and **Cashier**. Each role has different pages and features based on its responsibility.

This project is built using:
- Java
- JavaFX
- FXML
- Maven
- Scene Builder

## Short Guide

Run the project with:


mvn clean javafx:run

======================================================================= 

# Application Roles

The application has two main roles:

Barista is used to manage menu data and handle incoming orders from the cashier.
Cashier is used to create customer orders and process payments.

# Barista Features

The Barista tab contains three pages: Menu, Menu List, and Orders.

# Menu Page

The Menu page is used to input and save new menu items. Users can add a new menu item by entering the menu name, category, price, and ingredients. The page also includes input validation to prevent empty data. Saved menu items will be displayed on the Menu List page. The price format uses IDR/Rupiah.

# Menu List Page

The Menu List page displays all saved menu items in a table. Users can search menu items, refresh the table, delete a selected menu item, and delete all menu items with confirmation. The table also displays menu statuses such as Approved and Pending Approval.

# Orders Page

The Orders page is used to manage customer orders sent from the cashier. Baristas can view incoming orders, search orders, assign an order, complete an order, cancel an order, and refresh order data. The order table displays customer name, product, order date, and order status.

======================================================================= 

# Cashier Features

The Cashier tab contains three pages: Menu, Orders, and Report.

# Menu Page

The Cashier Menu page is used to create customer orders. Users can input the customer name, select menu items, filter menu items by category, add selected items to the current order, select a payment method, and receive payment. After payment is received, the order will be sent to the Barista Orders page.

Available category filters are All, Kopi, Coffee, Non-Coffee, and Pastry.

# Orders Page

The Cashier Orders page displays orders created by the cashier. Users can view cashier order history, customer name, ordered items, and order status.

# Report Page

The Report page is prepared for cashier reports and is currently under development.

======================================================================= 

## New Updates

This version includes separate role tabs for Barista and Cashier. The Dashboard page has been removed from navigation. The Barista navigation now only contains Menu, Menu List, and Orders, while the Cashier navigation only contains Menu, Orders, and Report.

The Barista UI has also been updated to match the Cashier design style. Functional category filters have been added to the Cashier Menu page. Customer name input has also been added when creating an order, so the customer name is now sent to the Barista Orders page instead of using the default Cashier Customer name.

The Menu List page now includes Delete and Delete All buttons, allowing users to remove selected menu items or clear all menu data with confirmation. Orders created by the cashier can now appear in the Barista Orders page. The package structure has also been updated to interva.sambikopi.

## Notes

This version still uses dummy or in-memory data. Because of that, data will reset when the application is closed. Orders and menu data are only stored while the application is running and are not permanently saved yet.

## Future Improvements

Possible future improvements include SQLite or MySQL database integration, login system for Barista and Cashier, printable receipt, sales report calculation, persistent order history, and daily transaction summary.

## Project Status

Sambi Kopi POS is currently in development. The main Barista and Cashier workflows are already available, while some features such as reports and database storage can be improved in future versions.