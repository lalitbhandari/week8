package week8;


/**
 * Write a description of class practiceProgram here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class practiceProgram
{
    String studentName;
    int studentId;
    int studentAge;
    double englishMarks;
    double mathMarks;
    double computerMarks;
    public practiceProgram(String name, int id, int age, double eng, double math, double cs){
        this.studentName =name;
        this.studentId = id;
        this.studentAge = age;
        this.englishMarks = eng;
        this.mathMarks = math;
        this.computerMarks =cs;
    }
    double total= this.englishMarks+this.mathMarks+this.computerMarks;
    double percentage = this.total *0.3;
    
      void studentInfo()
    {
        System.out.println(" total marks in all three subject is"+this.total);
        System.out.println("His total percentage in all three subject is"+this.percentage);
}}
