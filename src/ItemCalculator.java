public class ItemCalculator implements Runnable {
    private double result = 1;
    private double base;
    private double power;

    public ItemCalculator(double base, double power) {
        this.base = base;
        this.power = power;
    }

    public void run() {
           /*
           Vypocti a uloz do promenne result hodnotu base umocnenou na power - pouzij vhodnou metodu tridy Math
           */
        result = Math.pow(base, power);


    }

    public double getResult() { return result; }
}