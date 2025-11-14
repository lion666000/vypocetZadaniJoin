public class CalculatorProcesor {
    private double result = 0;


    public double calculateResult(double base1, double power1, double base2, double power2) {

        /*
            Spocti result = ( base1 ^ power1 ) + (base2 ^ power2).
            Kde kazde pocitani v zavorkach (..) je pocitana ve vlasnim vlakne pouzitim metody calculate() tridy ItemCalculator
        */
        /*
        Thread vlaknoA = new Thread(() -> {
            ItemCalculator calculator = new ItemCalculator(base1,power1);
            calculator.run();


        });

        Thread vlaknoB = new Thread(() -> {
            ItemCalculator calculator = new ItemCalculator(base2,power2);
            calculator.run();

        });

         */

        ItemCalculator item1Calculator = new ItemCalculator(base1, power1);
        ItemCalculator item2Calculator = new ItemCalculator(base2, power2);

        Thread vlaknoA = new Thread(item1Calculator);
        Thread vlaknoB = new Thread(item2Calculator);



        vlaknoA.start();
        vlaknoB.start();

        try {
            vlaknoA.join();
            vlaknoB.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        result = item1Calculator.getResult() + item2Calculator.getResult();

        return result;
    }
}