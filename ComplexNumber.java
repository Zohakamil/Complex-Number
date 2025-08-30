public class ComplexNumber {
    private double real;
    private double imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real=real;
        this.imaginary=imaginary;
    }

    public double getReal() {
        return real;
    }

    public double getImaginary(){
        return imaginary;
    }

    public ComplexNumber add(ComplexNumber other){
        return new ComplexNumber(this.real+other.real,this.imaginary+other.imaginary);
    }

    public ComplexNumber sub(ComplexNumber other){
        return new ComplexNumber(this.real-other.real,this.imaginary-other.imaginary);
    }

    public ComplexNumber multiply(ComplexNumber other){
        return new ComplexNumber(
                this.real*other.real-this.imaginary*other.imaginary,
                this.imaginary*other.real+other.real*this.imaginary
                );
    }

    public ComplexNumber divide(ComplexNumber other){
       double r=this.real*other.real+this.imaginary*other.imaginary;
       double real1=r/this.imaginary*other.imaginary;
       double i=this.imaginary*other.real-this.real*other.imaginary;
       double imaginary1=i/this.imaginary*other.imaginary;
       return new ComplexNumber(real1,imaginary1);
    }

    public ComplexNumber conjugate(){
        return new ComplexNumber(real,-imaginary);
    }

    public double magnitude(){
        return Math.sqrt(real*real+imaginary*imaginary);
    }

    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        } else {
            return real + " - " + (-imaginary) + "i";
        }
    }
}


