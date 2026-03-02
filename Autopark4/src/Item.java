public abstract class Item {
    private double price;
    private int invQuantity;
    private int soldQuantity;
    private int cartQuantity;

    public Item(double price, int invQuantity){
        this.price = price;
        this.invQuantity = invQuantity;
        this.soldQuantity = 0;
    }

    public int getCartQuantity () {
        return cartQuantity;
    }

    public void setCartQuantity (int quantity) {
        cartQuantity = quantity;
    }

    public void setUpdateInventoryQuantity (int quantity) {
        invQuantity = quantity;
    }

    public double getPrice(){return price;}
    public int getInvQuantity(){return invQuantity;}
    public int getSoldQuantity(){return soldQuantity;}
    public void setSoldQuantity (int quantity) {
        soldQuantity = soldQuantity + quantity;
    }
}