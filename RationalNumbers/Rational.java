public class Rational{
    private int num,den;

    Rational(){
        this.num=0;
        this.den=1;
    }
    Rational(int a , int b)
    {
        if(b==0){
            throw new MatchException("Denominator cannot be zero", null);
        }
        int gcd = gcd(a, b);
        this.num=a/gcd;
        this.den=b/gcd;
    }
    public void setNumerator(int a)
    {
        this.num=a;
    }
    public void setDenominator(int a)
    {
        this.den=a;
    }
    public int getNumerator(){
        return this.num;
    }
    public int getDenominator(){
        return this.den;
    }
    public Rational add(Rational other)
    {
        int num = (this.num*other.den) + (this.den * other.num);
        int den = this.den * other.den;
        Rational newRational = new Rational(num,den);
        return newRational;
    }
    
    public Rational subtract(Rational other)
    {
        int num = (this.num*other.den) - (this.den * other.num);
        int den = this.den * other.den;
        Rational newRational = new Rational(num,den);
        return newRational;
    }
    
    public Rational multiply(Rational other)
    {
        int num = this.num * other.num ;
        int den = this.den * other.den;
        Rational newRational = new Rational(num,den);
        return newRational;
    }
    
    public Rational divide(Rational other)
    {
        if(other.num == 0){
            throw new MatchException("Numerator cannot be zero", null);
        }
        int num = (this.num*other.den) ;
        int den = this.den * other.num;
        Rational newRational = new Rational(num,den);
        return newRational;
    }
    public int gcd(int a , int b){
        if(b==0) return a;
        return gcd(b , a % b);
    }
    @Override
    public String toString(){
        if(den==1) return String.valueOf(num);
        return num+ "/" +den ;
    }
}