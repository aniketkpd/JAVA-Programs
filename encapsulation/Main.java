//Encapsulation

class Student
{
    private String name;
    private int roll;

    //creating getter and setter

    public String getName()
    {
        return this.name;
    }
    public int getRoll()
    {
        return this.roll;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setRoll(int roll)
    {
        this.roll = roll;
    }

}



public class Main
{
    public static void main(String[] args) 
    {
        Student aniket = new Student();
        System.out.println(aniket.getName());
        aniket.setName("Aniket");
        System.out.println(aniket.getName());

        System.out.println(aniket.getRoll());
        aniket.setRoll(80);
        System.out.println(aniket.getRoll());

    }
}