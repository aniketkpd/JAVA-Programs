public class Main 
{
    public static void main(String[] args) 
    {
        Student Aniket = new Student("Aniket Kumar Prasad", 80);
        System.out.println(Aniket);
    }
}


class Student
{
    //Instance variable
    int rollNumber;
    String name;

    public Student(String name, int rollNumber)
    {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String toString()
    {
        return "Name: "+this.name+ "\nRoll Number: "+this.rollNumber;
    }
}