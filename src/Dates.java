public class Dates {
    private int day;
    private int month;
    private int year;

    public Dates(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public static Dates compareDate(Dates x, Dates y) {
        if (x.getYear() > y.getYear()) {
            return y;
        } else if (x.getYear() < y.getYear()) {
            return x;
        } else {
            if (x.getMonth() > y.getMonth()) {
                return y;
            } else if (x.getMonth() < y.getMonth()) {
                return x;
            } else {
                if (x.getDay() > y.getDay()) {
                    return y;
                } else if (x.getDay() < y.getDay()) {
                    return x;
                }
            }
        }
        return x;
    }

    public static Boolean equalDate(Dates x, Dates y) {
        return x.getYear() == y.getYear() && x.getMonth() == y.getMonth() && x.getDay() == y.getDay();
    }
}