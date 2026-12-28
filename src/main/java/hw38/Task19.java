package hw38;

public class Task19 {
    public static void main(String[] args) {
        Notification[] notifications = {
                new EmailNotification(),
                new SmsNotification()
        };
        int smsCount = 0;
        for (Notification notification: notifications){
            notification.send();
            if (notification instanceof SmsNotification){
                smsCount++;
            }
        }
        System.out.println(smsCount);
    }
}
