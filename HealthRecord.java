//680610796 Siriphum Udthakhum
public class HealthRecord {
    // Instance field
    private int height;  // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;            // count number of objects
    private static double averageHeight = 0.0; // track average height

    public HealthRecord(int height) {
        setHeight(height);
        counter++; // count this object after its height is in the average
    }

    public int getHeight() {
        return this.height;
    }

    // checks the height, saves it, and updates tallest/shortest/average
    public void setHeight(int height) {
        // height is still 0 only while the constructor is running
        boolean isNewRecord = (this.height == 0);
        int previousHeight = this.height;

        // Valid if between 30 and 275 (both ends included), otherwise use default
        if (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        // Track tallest/shortest using the height that was actually saved
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        // Update the average with the height that was actually saved
        if (isNewRecord) {
            // new object: y' = (y*n + x) / (n+1), also works when n = 0
            averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        } else {
            // existing object: swap its old height for the new one, n is unchanged
            averageHeight += (double) (this.height - previousHeight) / counter;
        }
    }

    // Static method: returns the tallest height of all objects
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Static method: returns the shortest height of all objects
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Static method: returns the average height of all objects
    public static double getAverageHeight() {
        return averageHeight;
    }

    // Returns a text with this object's height
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns a text with the tallest, shortest and average heights of the class
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + String.format("%.2f", getAverageHeight());
    }

    // Displays the tallest, shortest and average heights of the class
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}