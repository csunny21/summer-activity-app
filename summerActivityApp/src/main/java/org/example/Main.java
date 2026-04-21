package org.example;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {

    // tell java in advance what we want it to return
    public static void main(String[] args) {
        //Activity Object called archeryBeginners
        // In order to activate constructors from Activity class use new
        // Calling method
        Activity archeryBeginners =  new Activity(
                "Archery For Beginners",
                "Glasgow",
                "Mon, Wed",
                "10am-12pm",
                50.50);

        // extract data from activity class with .get
        System.out.println(archeryBeginners.getTitle());
        // setting new title
        archeryBeginners.setTitle("Archery for Juniors ");
        System.out.println(archeryBeginners.getTitle());

        Activity swimmingInflatables = new Activity(
                "Inflatables Pool Session",
                "Edinburgh",
                "Wed",
                "2:30-4:30pm",
                4.20);

        System.out.println(swimmingInflatables);

        //calling custom method created in Activity class
        System.out.println(archeryBeginners.generateBio());
        System.out.println(swimmingInflatables.generateBio());

        // creating a variable, head to child class and find constructor
        Child asma = new Child(
                "Asma",
                LocalDate.of(2012,04,12),
                "078231431135",
                "Allergic to peanuts");

        System.out.println(asma);

        //user object
        // specified in contructor, only expect two pieces of data
        // list<child> already dealt with
        User laura = new User("Laura", "laura.jona@gmail.com");
        laura.addChild(asma);
        System.out.println(laura.getChildren());


        Child bethma = new Child(
                "Bethma",
                LocalDate.of(2010,6,21),
                "4534254",
                "Allergic to peanuts");


        // calling methods
        Booking booking = new Booking(swimmingInflatables, laura, asma );
       // Booking booking2 = new Booking(archeryBeginners, laura, bethma);

        //calling confirmation message
        System.out.println(booking.confirmationMessage());
       // System.out.println(booking2);

        MusicActivity pianoClub = new MusicActivity(
                "Piano Club",
                "Dundee",
                "Thurs",
                "4-5pm",
                18.89,
                "Piana",
                2);

        System.out.println(pianoClub.generateBio());
        System.out.println(pianoClub);

        SportsActivity netBallClub = new SportsActivity(
                "Junior Netball",
                "Dundee",
                "Mon",
                "5-6pm",
                8.9,
                "Netball",
                1);
        System.out.println(netBallClub.generateBio());

        ArrayList<Activity> activities = new ArrayList<Activity>();
        activities.add(archeryBeginners); // activity object - parent class
        activities.add(swimmingInflatables); // activity object - parent class
        activities.add(pianoClub); // music activity object - sub class
        activities.add(netBallClub); // sports activity object - sub class

        //enhanced for loop uses : collection iterating over
        // type specified
        // polymorphism
        for (Activity activity : activities) {
            System.out.println(activity.generateBio()); // alter methods to bring back
        }

        System.out.println(archeryBeginners.matches("Glasgow"));
        System.out.println(swimmingInflatables.matches("London"));


        System.out.println(pianoClub.matches(20));
        System.out.println(netBallClub.matches(2));

        System.out.println(pianoClub.matches("London", 20));
    }
}
