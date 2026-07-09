package com.fooddelivery.model;

public class Restaurant {

    private int restaurantId;
    private int ownerId;
    private String name;
    private String cuisineType;
    private String description;
    private String address;
    private double rating;
    private int deliveryTime;
    private String imagePath;
    private boolean isActive;

    // Default Constructor
    public Restaurant() {
    }

    // Parameterized Constructor
    public Restaurant(int restaurantId, int ownerId, String name,
                      String cuisineType, String description,
                      String address, double rating,
                      int deliveryTime, String imagePath,
                      boolean isActive) {

        this.restaurantId = restaurantId;
        this.ownerId = ownerId;
        this.name = name;
        this.cuisineType = cuisineType;
        this.description = description;
        this.address = address;
        this.rating = rating;
        this.deliveryTime = deliveryTime;
        this.imagePath = imagePath;
        this.isActive = isActive;
    }

    // Getters and Setters

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(int deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Restaurant [restaurantId=" + restaurantId +
                ", ownerId=" + ownerId +
                ", name=" + name +
                ", cuisineType=" + cuisineType +
                ", description=" + description +
                ", address=" + address +
                ", rating=" + rating +
                ", deliveryTime=" + deliveryTime +
                ", imagePath=" + imagePath +
                ", isActive=" + isActive + "]";
    }
}
