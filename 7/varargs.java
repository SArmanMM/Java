
class varargs {
    public static void main(String[] args) {
            System.out.printf("Average is: %.1f", avg(1, 2, 3, 4));
    }
    static double avg(double... a) {
        double sum = 0;
        for (double i : a) {
            sum += i;
        }
        return sum / a.length;
    }
}