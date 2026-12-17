class Notification9 {
    String recipient;
    String message;

    Notification9(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}

class EmailNotification9 extends Notification9 {
    String subject;
    boolean attachment;

    EmailNotification9(String recipient, String message,
                       String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification9(EmailNotification9 e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("EMAIL: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification9 extends Notification9 {
    String phone;
    int limit;

    SMSNotification9(String recipient, String message,
                     String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    SMSNotification9(SMSNotification9 s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        String msg = message;

        if (msg.length() > limit) {
            msg = msg.substring(0, limit);
        }

        System.out.println("SMS: " + phone);
        System.out.println("Message: " + msg);
    }
}

class PushNotification9 extends Notification9 {
    String deviceId;
    String priority;

    PushNotification9(String recipient, String message,
                       String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification9(PushNotification9 p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("PUSH: " + recipient);
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}

class Main9 {
    public static void main(String[] args) {
        EmailNotification9 e =
            new EmailNotification9("Anu", "Your order is ready",
                                   "Order Update", true);

        SMSNotification9 s =
            new SMSNotification9("Anu", "Your order is ready",
                                 "9876543210", 10);

        PushNotification9 p =
            new PushNotification9("Anu", "Your order is ready",
                                  "DEVICE101", "High");

        EmailNotification9 e2 = new EmailNotification9(e);
        SMSNotification9 s2 = new SMSNotification9(s);
        PushNotification9 p2 = new PushNotification9(p);

        e2.send();
        s2.send();
        p2.send();
    }
}