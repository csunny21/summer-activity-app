package org.example;

public class MusicActivity extends Activity {

    private String instrument;
    private int grade;

    // constructor
    public MusicActivity(String titleData,
                         String locationData,
                         String dayRangeData,
                         String timeRangeData,
                         double pricePerWeekData,
                         String instrumentData,
                         int gradeData) {

             super(titleData,
                locationData,
                dayRangeData,
                timeRangeData,
                pricePerWeekData);
        this.instrument = instrumentData;
        this.grade = gradeData;
    }
    @Override
    public String generateBio() {
       return super.generateBio() + " | Instrument: " + this.instrument
               + "Grade: " + this.grade;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}
