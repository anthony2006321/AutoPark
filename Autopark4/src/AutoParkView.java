import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AutoParkView  {
    private AutoParkApp controller;

    private static int x = 20;
    private static int y = 25;
    // views width
    private static int viewX = 300;
    // views height
    private static int viewY = 250;
    // y space between labels
    private static int labelY = 30;
    // view two label space
    private static int viewPadding = 20;
    private static int viewTextFieldX = 90;
    private static int viewTextFieldY = 15;
    private static int buttonX = 100;
    private static int buttonY = 15;

    ListView<Item> listViewInventory = new ListView();
    ListView<Item> listViewCart = new ListView();
    ListView<Item> listViewPopular = new ListView();
    TextField textFieldSales = new TextField();
    TextField textFieldSale = new TextField();
    TextField textFieldRevenue = new TextField();
    Button btnCart = new Button("Add to Cart");
    Button btnRemoveItem = new Button("Remove Item");
    Button btnCompleteSale = new Button("Complete Sale");
    Button btnResetStock = new Button("Reset Stock");
    TextField cartTotal = new TextField("$0.00");

    public AutoParkView (Stage stage, AutoParkApp ctr) {
        controller = ctr;
        Label labelInventory = new Label("Park Inventory: ");
        labelInventory.relocate(x,y);

        Label labelCart = new Label("Current Cart: ");
        labelCart.relocate(x + 5 + viewX,y);

        cartTotal.setEditable(false);
        cartTotal.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0; -fx-font-size: 12px;");
        cartTotal.relocate(x + 73 + viewX,y);

        Label labelParkSummary = new Label("Park Summary:");
        labelParkSummary.relocate(x + 2.03 * viewX,y);

        Label labelSales = new Label("# Sales: ");
        labelSales.relocate(x + 2.05 * viewX,y + labelY);

        Label labelRevenue = new Label("Revenue: ");
        labelRevenue.relocate(x + 2.05 * viewX,y + 2 * labelY);

        Label labelSale = new Label("$ / Sale: ");
        labelSale.relocate(x + 2.05 * viewX,y + 3 * labelY);

        Label labelPopular = new Label("Most Popular Items: ");
        labelPopular.relocate(x + 2.03 * viewX,y + 4 * labelY);

        listViewInventory.setPrefSize(viewX ,viewY);
        listViewInventory.relocate(viewPadding  ,y + viewPadding);
        listViewInventory.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, newItem) -> {
            if (newItem != null) {
                btnCart.setDisable(false);
            }
        });

        listViewCart.setPrefSize(viewX ,viewY);
        listViewCart.relocate(x + viewX + viewPadding/4,y + viewPadding);
        listViewCart.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, newItem) -> {
            if (newItem != null) {
                btnRemoveItem.setDisable(false);
                btnCompleteSale.setDisable(false);
            }
        });

        listViewCart.setCellFactory(lv -> new ListCell<Item>() {
            @Override
            protected void updateItem(Item item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getCartQuantity() + "x " + item.toString() + " - $" + item.getPrice());

                }
            }
        });

        listViewPopular.setPrefSize(viewX / 2 ,viewY / 2);
        listViewPopular.relocate(x + (2 * viewX) + viewPadding/2,6 * y + viewPadding);

        textFieldSales.setPrefSize(viewTextFieldX ,viewTextFieldY );
        textFieldSales.relocate(x + 2.24 * viewX,y + 25);
        textFieldSales.setText("0");

        textFieldRevenue.setPrefSize(viewTextFieldX ,viewTextFieldY );
        textFieldRevenue.relocate(x + 2.24 * viewX,y + 56);
        textFieldRevenue.setText("0.0");

        textFieldSale.setPrefSize(viewTextFieldX ,viewTextFieldY );
        textFieldSale.relocate(x + 2.24 * viewX,y + 88);
        textFieldSale.setText("N/A");

        btnCart.setPrefSize(buttonX, buttonY);
        btnCart.relocate(x + 90, y + viewY + 30);
        btnCart.setDisable(true);
        btnCart.setOnAction(e -> {
            Item selectedItem = listViewInventory.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                controller.addItemToCart(selectedItem);
                controller.refreshInventory();
            }
        });

        btnRemoveItem.setPrefSize(buttonX, buttonY);
        btnRemoveItem.relocate(x + 350, y + viewY + 30);
        btnRemoveItem.setDisable(true);
        btnRemoveItem.setOnAction(e -> {
            Item selectedItem = listViewCart.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                controller.removeItemFromCart(selectedItem);
                controller.refreshInventory();
            }
        });

        btnCompleteSale.setPrefSize(buttonX, buttonY);
        btnCompleteSale.relocate(x + 470, y + viewY + 30);
        btnCompleteSale.setDisable(true);
        btnCompleteSale.setOnAction(e -> {
            controller.completeSale();
        });

        btnResetStock.setPrefSize(buttonX, buttonY);
        btnResetStock.relocate(x + 640, y + viewY + 30);
        btnResetStock.setOnAction(e -> {
            controller.resetUI();

        });

        Pane root = new Pane(labelInventory, labelCart, labelParkSummary, labelSales, labelRevenue, labelSale, labelPopular, listViewInventory, listViewCart, listViewPopular,
                textFieldSales, textFieldRevenue,  textFieldSale, btnCart, btnRemoveItem, btnResetStock, btnCompleteSale, cartTotal);

        Scene scene = new Scene(root, 800, 350);

        stage.setTitle("VroomVille Vehicle Haven - Sales and Inventory");
        stage.setScene(scene);
        stage.show();
    }

    public boolean isCartEmpty() {
        return listViewCart.getItems().isEmpty();
    }

    public void populateInventory (ObservableList<Item> items) {
        ObservableList<Item> itemsWithInventory =  FXCollections.observableArrayList();
        for (Item item : items) {
            if (item.getInvQuantity() > 0) {
                itemsWithInventory.add(item);
            }
        }
        listViewInventory.refresh();
        listViewInventory.setItems(itemsWithInventory);
    }

    public void populatePopularItems (ObservableList<Item> items) {
        listViewPopular.setItems(items);
    }

    public void populateSummary (double revenue) {

         textFieldRevenue.setText(String.valueOf(revenue));

    }

    public void addItemToCart (Item item) {
        listViewCart.getItems().add(item);
    }

    public void removeItemFromCart (Item item) {
        listViewCart.getItems().remove(item);
    }

    public void resetView () {
        listViewInventory.getItems().clear();
        listViewPopular.getItems().clear();
        listViewCart.getItems().clear();
        textFieldSales.setText("0");
        textFieldSale.setText("N/A");
        textFieldSale.setText("0.0");
        cartTotal.setText("0.0");
        listViewInventory.refresh();
        listViewPopular.refresh();
        listViewCart.refresh();
    }
}