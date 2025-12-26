package week8;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String [] args){
        calculator calc= new calculator(); // default constructor or non paramiterized comstructor 
        
        // instance 
        calc.displayInfo();
        calc.add(10, 20); // actual parameter
        
        calc.getFixedNumber();
        System.out.println(calc.getFixedNumber());
        
        int fixNum =calc.getFixedNumber();
        System.out.println(fixNum);
        
        int mul = calc.multiply(10,29);
        
        
        // static methods invocation or calling ststic methods
        int sqr =calculator.square(20);
        System.out.println("The square of the given number is: "+sqr);
        
        
        
        
        
        practiceProgram c1 =new practiceProgram("lalit bhandari",101,19,78,89,98);
        c1.studentInfo();
        
        
    }
}