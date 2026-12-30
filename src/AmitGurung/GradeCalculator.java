package AmitGurung;

import java.util.List;

public class GradeCalculator {
    public static double calculateAverage(List<Double> grades) {
        if (grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
}