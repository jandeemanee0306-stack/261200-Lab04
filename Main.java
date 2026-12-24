public class Main {
    public static void main(String[] args) {
        HealthRecord first = new HealthRecord(170);
        System.out.println(first.getDetails());
        HealthRecord.displayClassDetails();

        HealthRecord second = new HealthRecord(180);
        System.out.println("\n" + second.getDetails());
        HealthRecord.displayClassDetails();

        HealthRecord third = new HealthRecord(10); // invalid, uses default 165
        System.out.println("\n" + third.getDetails());
        HealthRecord.displayClassDetails();

        first.setHeight(160); // change an existing record
        System.out.println("\n" + first.getDetails());
        HealthRecord.displayClassDetails();
    }
}