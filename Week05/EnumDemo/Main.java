package Week05.EnumDemo;

public class Main {
    public static void main(String[] args) {
        Day day = Day.SUNDAY;
        // System.out.println(day);
        // System.out.println(day.getDayCount());

        switch (day) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY:
                System.out.println("Weekday");
                break;
        
            case SATURDAY, SUNDAY:
                System.out.println("Weekend");
                break;
        }
    }
}
