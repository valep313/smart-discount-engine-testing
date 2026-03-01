public class SubscriptionManager {
    public double calculatePrice(User user) {
        double price = 0.0;
        double discount = 0.0;
        int age = user.getAge();
        String subscriptionType = user.getSubscriptionType();

        if (age > 0 && age < 18) {
            discount = 0.20;
        } else if (age >= 650) {
            discount = 0.40;
        }

        if (subscriptionType.equalsIgnoreCase("annual")) {
            price = 100.0;
        } else {
            price = 10.0;
        }
        return price * (1 - discount);
    }
}
