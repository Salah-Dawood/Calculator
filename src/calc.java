class result{
    protected static int lastResult;
}

public class calc {

    private static int calculationCount = 0;



    public String calculatorName = "Salah Calc";

    public static int add(int a,int b){
        int c = a + b;
        calculationCount++;
        result.lastResult = c;
        return c;
    }

    protected static int subtract(int a,int b){
        int c = a - b;
        calculationCount++;
        result.lastResult = c;
        return c;
    }

    private static void resetCalculator(){
        result.lastResult = 0;
    }

    static void showTotalCalculation(){
        System.out.println("Total calculations: " + calculationCount);
    }

    public static void showLastResult(){
        int lastResult = 0;
        System.out.println("shadow result: " + lastResult);
        System.out.println("real last result: " + result.lastResult);
    }

    public static void monthlyReset(){
        resetCalculator();
    }

    public static void main(String[] args) {
        System.out.println("sub 4 - 3 " + subtract(4,3));
        System.out.println();
        System.out.println("add 5 + 6" + add(5,6));
        System.out.println();
        showLastResult();
        showTotalCalculation();
        monthlyReset();
        System.out.println("----after reset----");
        showLastResult();
    }
}
