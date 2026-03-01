/**
 * Model class representing a User.
 * Data is kept private to ensure state consistency during test execution.
 */

public class User {
    private String name;
    private int age;
    private String subscriptionType;
    private String email;
    private String password;


    public User(String name, int age, String subscriptionType,String email, String password ){
        this.name = name;
        this.age = age;
        this.subscriptionType = subscriptionType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }

    public void setSubscriptionType(String subscriptionType) {
        this.subscriptionType = subscriptionType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
