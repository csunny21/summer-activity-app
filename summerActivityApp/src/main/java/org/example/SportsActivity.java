package org.example;

// extends will support parent to child class
// need to think of additional as it will inherit from Activity
public class SportsActivity extends Activity {

    //properties
    private String sportType;
    private int skillLevel;

    //constructor
    // adding in properties from both adult, and child class
    public SportsActivity(String titleData,
                          String locationData,
                          String dayRangeData,
                          String timeRangeData,
                          double pricePerWeekData,
                          String sportTypeData,
                          int skillLevelData) {
        //super deals with elsewhere in parent class
        super(titleData,
                locationData,
                dayRangeData,
                timeRangeData,
                pricePerWeekData);
        this.sportType = sportTypeData;
        this.skillLevel = skillLevelData;
    }

    // must be same name as parent class generateBio for override
    // expecting it to return string so we use return
    @Override
    public String generateBio() {
        return super.generateBio() + " | Sport: " + this.sportType
                + "Skill Level: " + this.skillLevel;
    }

    // getters and setter, only need the two properties for sports

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public int getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(int skillLevel) {
        this.skillLevel = skillLevel;
    }
}
