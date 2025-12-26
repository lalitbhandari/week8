package week8;


/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    // instance method 
    // <access modifire> <method-type> <return-type> < method-name> <parameter or parameter>
    
    
    // void return type + no parameter
    public void displayInfo(){
        System.out.println("Welcome to calculator app.");
    }
    
    // void return type + with parameter
    public void add(int a, int b)//  formal parameters 
    {
        System.out.println("The sum of two number are "+(a+b));
    }
    
    
    // return type + no parameters
    public int getFixedNumber(){
        return 10;
    }
    
    
    // return type with parameter
    public int multiply(int a, int b){
        return a*b;
    }
    
    // static --> return type + parameter
    public static int square(int a){
        return a*a;
    }
    
}