package common.interfaces;

import common.models.Restaurant;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface IRestaurantService extends Remote {
    List<Restaurant> getAllRestaurants() throws RemoteException;

    Restaurant getRestaurantById(String restaurantId) throws RemoteException;

    List<Restaurant> searchRestaurants(String query) throws RemoteException;
}
