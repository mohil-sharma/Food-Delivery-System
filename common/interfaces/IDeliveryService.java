package common.interfaces;

import common.models.DeliveryPerson;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IDeliveryService extends Remote {
    String addDeliveryPerson(String name, String phone, String vehicleNumber) throws RemoteException;

    DeliveryPerson getAvailableDeliveryPerson() throws RemoteException;

    boolean assignDelivery(String orderId, String restaurantId, String deliveryAddress) throws RemoteException;

    DeliveryPerson getDeliveryPersonById(String deliveryPersonId) throws RemoteException;

    List<DeliveryPerson> getAllDeliveryPersons() throws RemoteException;
}
