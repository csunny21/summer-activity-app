package org.example;

public class Booking {

    //Attributes
    private Activity activity;
    private User user;
    private Child child;
    private Boolean isActive;

    //Constructor
    public Booking(Activity activityData, User userData, Child childData) {
        if (!userData.isResponsibleFor(childData)) {
            throw new IllegalArgumentException("Booking failed, child is not registered to parent");
        }
            this.activity = activityData;
            this.user = userData;
            this.child = childData;
            this.isActive = true;
       // } else {
         //   System.out.println("Booking failed this child is not registered to this parent");
    }

    //Custom Method
    public String confirmationMessage() {
        return this.user.getName() + " , your booking for  "
                + this.child.getName() + " is confirmed. Activity details are: "
                + this.activity.generateBio(); // calling get.Name
    }

    // Getter and Setters
    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Child getChild() {
        return child;
    }

    public void setChild(Child child) {
        this.child = child;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
