public class Ques27 {
    public static String monthSeason(int month) {
        if (month > 0 && month <= 12) {
            if (month >= 3 && month <= 5) {
                return "Spring";
            } else if (month >= 6 && month <= 8) {
                return "Summer";
            } else if (month >= 9 && month <= 11) {
                return "Autumn";
            } else {
                return "Winter";
            }
        }
        return "Invalid month";
    }

    public static void main(String args[]) {
        System.out.println(monthSeason(6));
    }
}
