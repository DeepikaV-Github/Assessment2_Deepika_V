public class TrainingModule {

    private String title;
    private int durationInHrs;

    public TrainingModule(String title, int durationInHrs){
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    public String getTitle() {
        return title;
    }
    public int getDurationInHrs() {
        return durationInHrs;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDurationInHrs(int durationInHrs) {
        this.durationInHrs = durationInHrs;
    }

    public String toString(){
        return title + "| Duration : " + durationInHrs + "hrs";
    }
}
