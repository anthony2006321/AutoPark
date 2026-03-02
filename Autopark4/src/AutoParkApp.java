import javafx.application.Application;
import javafx.stage.Stage;

public class AutoParkApp extends Application {
    private AutoParkView view = null;
    private AutoPark model = null;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        view = new AutoParkView(stage, this);
        model = AutoPark.createPark();
        initializeView();
    }

    public void initializeView() {
        view.populateInventory(model.getItems());
        view.populateSummary(model.getRevenue());
        view.populatePopularItems(model.getMostPopularItems());
    }

    public void refreshInventory() {
        view.populateInventory(model.getItems());
    }

    public void resetUI () {
        view.resetView();
        model = AutoPark.createPark();
        initializeView();
    }

    public void addItemToCart(Item item) {
        int inv = item.getInvQuantity();
        int itemsInCart = item.getCartQuantity();
        // add to cart
        if (inv > 0) {
            inv = inv - 1;
            item.setCartQuantity(itemsInCart + 1);
            item.setUpdateInventoryQuantity(inv);

            //  is item already in the cart?
            if (itemsInCart > 0) {
                view.listViewCart.refresh();
            } else {
                view.addItemToCart(item);
            }
            updateCartValue(item, true);

        }
    }

    public void removeItemFromCart(Item item) {
        int inv = item.getInvQuantity();
        int itemsInCart = item.getCartQuantity();
        // remove from cart
        inv = inv + 1;
        itemsInCart = itemsInCart - 1;
        item.setCartQuantity(itemsInCart);
        item.setUpdateInventoryQuantity(inv);
        // last item of the same type in the cart?
        if (itemsInCart == 0) {
                // last item in the cart list
                //remove item from cart list
                view.removeItemFromCart(item);
                view.listViewCart.refresh();
        }
        // check inventory list and see if item is present
        boolean isPresent = false;
        for (Item itm : view.listViewInventory.getItems()) {
                if (itm == item) {
                    isPresent = true;
                    break;
                }
            }
        if (!isPresent) {
                view.listViewInventory.getItems().add(item);
                view.listViewInventory.refresh();
            }
        updateCartValue(item, false );
        // are there any items left in the cart?
        if (view.isCartEmpty()) {
            view.btnRemoveItem.setDisable(true);
            view.btnCompleteSale.setDisable(true);
        }
        view.listViewCart.refresh();
    }

    private void updateCartValue (Item item, boolean add) {
        double price = item.getPrice();
        String text = view.cartTotal.getText().replace("$", "").trim();
        // Parse the numeric part
        double cartValue = Double.parseDouble(text);
        if (add) {
            cartValue = cartValue + price;
        }
        else {
            cartValue = cartValue - price;
        }
        view.cartTotal.setText("$" + String.format("%.2f", cartValue));
    }

    public void completeSale () {
        view.textFieldRevenue.setDisable(false);
        view.textFieldSales.setDisable(false);
        view.textFieldSale.setDisable(false);

        // update revenue textFieldRevenue
        String revText = view.textFieldRevenue.getText().replace("$", "").trim();
        double revenue = Double.parseDouble(revText);

        String crtTotalText = view.cartTotal.getText().replace("$", "").trim();
        double cartTotal = Double.parseDouble(crtTotalText);

        revenue = revenue + cartTotal;
        view.textFieldRevenue.setText("$" + String.format("%.2f", revenue));
        view.cartTotal.setText("$" + String.format("%.2f", 0.0));

        // update number of sales
        int numberSales = 0;
        for (Item itm : view.listViewCart.getItems()) {
            numberSales = numberSales + itm.getCartQuantity();
            int soldQuantity = itm.getSoldQuantity() + itm.getCartQuantity();
            itm.setSoldQuantity(soldQuantity);
            itm.setCartQuantity(0);
        }
        String numSalesText = view.textFieldSales.getText();
        int numSales = Integer.parseInt(numSalesText);
        numSales = numSales + numberSales;
        view.textFieldSales.setText(String.format("%d", numSales));
        // update $ / sale
        if (numSales > 0) {
            double revPerSale = revenue / numSales;
            view.textFieldSale.setText(String.format("%.2f", revPerSale));
        }
        view.listViewCart.getItems().clear();
        view.listViewCart.refresh();
        view.listViewInventory.refresh();
        view.textFieldRevenue.setDisable(true);
        view.textFieldSales.setDisable(true);
        view.textFieldSale.setDisable(true);
        view.btnRemoveItem.setDisable(true);
        view.btnCompleteSale.setDisable(true);
        updateMostPopularItems();
    }

    public void updateMostPopularItems () {
        view.listViewPopular.getItems().clear();
        view.populatePopularItems(model.getMostPopularItems());

    }
}