public class Main {
    public static void main(String[] args) {
    ComplexNumber c1 = new ComplexNumber(1,2);
    ComplexNumber c2 = new ComplexNumber(3,4);

    ComplexNumber sum= c2.add(c1);
    ComplexNumber diff= c2.sub(c1);
    ComplexNumber product= c1.multiply(c2);
    ComplexNumber division=c2.divide(c1);

    ComplexNumber conjugate= c1.conjugate();
    double mag=c1.magnitude();


        System.out.println(sum);
        System.out.println(diff);
        System.out.println(product);
        System.out.println(division);
        System.out.println(conjugate);
        System.out.println(mag);
        System.out.println(c1.toString());
    }
}
