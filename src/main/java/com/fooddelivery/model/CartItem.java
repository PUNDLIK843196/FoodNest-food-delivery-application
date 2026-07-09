package com.fooddelivery.model;

public class CartItem {

    private int cartItemId;
    private int cartId;
    private int menuId;
    private int quantity;
    private String itemName;
    private double price;
    private int restaurantId;
    private String imagePath;

    // Default Constructor
    public CartItem() {
    }

    // Parameterized Constructor
    public CartItem(int cartItemId,
            int cartId,
            int menuId,
            int quantity,
            String itemName,
            double price,
            int restaurantId,
            String imagePath) {

        this.cartItemId = cartItemId;
        this.cartId = cartId;
        this.menuId = menuId;
        this.quantity = quantity;
        this.itemName = itemName;
        this.price = price;
        this.restaurantId = restaurantId;
        this.imagePath = imagePath;
    }

    // Getters and Setters

    public int getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId) {
        this.cartItemId = cartItemId;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
    
    public int getRestaurantId() {
        return restaurantId;
    }
    
    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

	@Override
	public String toString() {
		return "CartItem [cartItemId=" + cartItemId + ", cartId=" + cartId + ", menuId=" + menuId + ", quantity="
				+ quantity + ", itemName=" + itemName + ", price=" + price + ", restaurantId=" + restaurantId
				+ ", imagePath=" + imagePath + "]";
	}

   
}
