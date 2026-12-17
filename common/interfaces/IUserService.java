package common.interfaces;

import common.models.User;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IUserService extends Remote {
    String registerUser(String name, String email, String phone, String address, String password)
            throws RemoteException;

    User authenticateUser(String email, String password) throws RemoteException;

    User getUserById(String userId) throws RemoteException;

    boolean updateWalletBalance(String userId, double amount) throws RemoteException;

    java.util.Map<String, User> getAllUsers() throws RemoteException;
}
