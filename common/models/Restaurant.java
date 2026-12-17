package common.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String restaurantId;
    private String name;
    private String cuisine;
    private String address;
    private double rating;
    private boolean isOpen;
    private List<MenuItem> menu;
    
    public Restaurant(String restaurantId, String name, String cuisine, String address, double rating) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisine = cuisine;
        this.address = address;
        this.rating = rating;
        this.isOpen = true;
        this.menu = new ArrayList<>();
    }
    
    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }
    
    // Getters and Setters
    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public boolean isOpen() { return isOpen; }
    public void setOpen(boolean open) { isOpen = open; }
    
    public List<MenuItem> getMenu() { return menu; }
    public void setMenu(List<MenuItem> menu) { this.menu = menu; }
    
    @Override
    public String toString() {
        return name + " - " + cuisine + " (Rating: " + rating + "⭐)";
    }
}
