
import java.util.*;

class DayTimeSlot {
    public String day;
    public int timeSlot;

    public DayTimeSlot(String day, int timeSlot) {
        this.day = day;
        this.timeSlot = timeSlot;
    }

    public String getDay() {
        return day;
    }

    public int getTimeSlot() {
        return timeSlot;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DayTimeSlot that = (DayTimeSlot) obj;
        return timeSlot == that.timeSlot && day.equals(that.day);
    }

    @Override
    public int hashCode() {
        return Objects.hash(day, timeSlot);
    }

    @Override
    public String toString() {
        return day + " - " + timeSlot + "h";
    }
}
