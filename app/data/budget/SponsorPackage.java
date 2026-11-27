package app.data.budget;

public class SponsorPackage {

    private int upfront;
    private int engagementMax;
    private int performanceMax;
    private int engagementActual;
    private int performanceActual;

    public SponsorPackage() {
        this.upfront = 0;
        this.engagementMax = 0;
        this.performanceMax = 0;
        this.engagementActual = 0;
        this.performanceActual = 0;
    }

    public SponsorPackage(int upfront, int engagementMax, int performanceMax) {
        this.upfront = upfront;
        this.engagementMax = engagementMax;
        this.performanceMax = performanceMax;
        this.engagementActual = 0;
        this.performanceActual = 0;
    }

    public void increaseEngagement(int increase) {
        this.engagementActual += increase;
    }

    public void increasePerformance(int increase) {
        this.performanceActual += increase;
    }

    public int getSponsorTotal() {
        return upfront + engagementActual + performanceActual;
    }

    public int getSponsorMax() {
        return upfront + engagementMax + performanceMax;
    }
}
