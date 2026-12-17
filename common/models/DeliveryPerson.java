package common.models;

import java.io.Serializable;

public class DeliveryPerson implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum DeliveryStatus {
        AVAILABLE, BUSY, OFFLINE
    }
    
    private String deliveryPersonId;
    private String name;
    private String phone;
    private String vehicleNumber;
    private DeliveryStatus status;
    private String currentOrderId;
    private double rating;
    
    public DeliveryPerson(String deliveryPersonId, String name, String phone, String vehicleNumber) {
        this.deliveryPersonId = deliveryPersonId;
        this.name = name;
        this.phone = phone;
        this.vehicleNumber = vehicleNumber;
        this.status = DeliveryStatus.AVAILABLE;
        this.rating = 4.5;
    }
    
    // Getters and Setters
    public String getDeliveryPersonId() { return deliveryPersonId; }
    public void setDeliveryPersonId(String deliveryPersonId) { this.deliveryPersonId = deliveryPersonId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    
    public DeliveryStatus getStatus() { return status; }
    public void setStatus(DeliveryStatus status) { this.status = status; }
    
    public String getCurrentOrderId() { return currentOrderId; }
    public void setCurrentOrderId(String currentOrderId) { this.currentOrderId = currentOrderId; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    @Override
    public String toString() {
        return name + " - " + vehicleNumber + " (" + status + ")";
    }
}
