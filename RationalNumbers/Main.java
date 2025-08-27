public class Main {
    public static void main(String[] args) {
        Rational r1 = new Rational(5, 20);
        Rational r2 = new Rational(15, 21);
        Rational r3 = r2.add(r1);
        System.out.println("Addition of "+r2+"and"+r1+ "is :"+r3);

        Rational r4 = r3.subtract(r1);
        System.out.println("Subtraction:"+r4);

        Rational r5 = r3.multiply(r4);
        System.out.println("Multiplication : "+r5);

        Rational r6 = r5.divide(r3);
        System.out.println("Division : "+r6);
    }
}
