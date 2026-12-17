package common.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface INotificationService extends Remote {
    void sendNotification(String userId, String message) throws RemoteException;
    // We need to move Notification inner class or create a DTO, but for now let's
    // see if we can use it.
    // Actually the Notification inner class in NotificationService is static so it
    // can be used if public.
    // However, it's better to return Strings or a DTO.
    // The previous implementation returned List<Notification>.
    // Let's create a separate Notification model or just return simple strings for
    // now to match strict requirements if any.
    // But wait, the existing code uses NotificationService.Notification.
    // I should check if I can separate it or just use it.
    // For RMI, the return type must be Serializable.
    // NotificationService.Notification does NOT implement Serializable.

    // So I need to modify NotificationService.java first to make Notification
    // serializable,
    // OR move it to a separate file.
    // Given the constraints, I will create a new Notification model in
    // common/models
    // and update NotificationService to use it.

    // For this interface, I'll use common.models.Notification (will create it
    // next).
    List<common.models.Notification> getNotifications(String userId) throws RemoteException;
}
