package org.example;

// abstract key word activity can never be instantiated
public class Activity {

    // attributes or properties
    // adhering to Encapsulation, what happens in class stays in class
    private String title;
    private String location;
    private String dayRange;
    private String timeRange;
    private double pricePerWeek;

    //camel casing
    //constructor public
    //titleData is differentiating between property
    public Activity(String titleData,
                    String locationData,
                    String dayRangeData,
                    String timeRangeData,
                    double pricePerWeekData) {

            this.title = titleData; // assigning of those properties
            this.location = locationData;
            this.dayRange = dayRangeData;
            this.timeRange = timeRangeData;
            this.pricePerWeek = pricePerWeekData;
    }

    //custom method
    //method overloading
    // return boolean if match location that passing in
    public boolean matches(String searchLocation) {
        return this.location.contains(searchLocation);
    }

    // returns true if within budget price
    // returns false if not within budget price
    public boolean matches(double maxPrice) {
        return this.pricePerWeek <= maxPrice;
    }

    // overloading by type and amount of parameters
    public boolean matches(String searchLocation, double maxPrice ) {
        return this.location.contains(searchLocation) &&
                this.pricePerWeek <= maxPrice;
    }


    //custom method
    //encapsulation
    //concatenate
    public String generateBio() {

        String activityBio = this.title + " takes place at " + this.location + " on " + this.dayRange +
                " at " + this.timeRange + ". Weekly price " + this.pricePerWeek;
        return activityBio;
    }

    //access data, should have getter/setters

    // still inside class, outside of constructor
    //accessible - public
    //method that brings back title
    public String getTitle() {
        return this.title;
    }

    //changing title if need to
    //accessible from elsewhere public
    //Parameter what we expect to be
    public void setTitle(String newTitle) {
        this.title = newTitle;
    }

    // every getter and setter for every property in class
    public String getLocation() {
        return this.location;
    }

    //methods to change in main space
    public void setLocation(String newLocation) {
        this.location = newLocation;
    }

    public String getDayRange() {
        return dayRange;
    }

    public void setDayRange(String dayRange) {
        this.dayRange = dayRange;
    }

    public String getTimeRange() {
        return timeRange;
    }

    public void setTimeRange(String timeRange) {
        this.timeRange = timeRange;
    }

    public double getPricePerWeek() {
        return pricePerWeek;
    }

    public void setPricePerWeek(double pricePerWeek) {
        this.pricePerWeek = pricePerWeek;
    }

    //getters return type
    //setters are void, do not return
}


