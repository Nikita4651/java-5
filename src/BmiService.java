public class BmiService {
    public int calculate(double meters, int kg) {
        double bmiIndex = kg / (meters * meters);
        return (int) bmiIndex;
    }
}
