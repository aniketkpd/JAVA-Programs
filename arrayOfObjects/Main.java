import java.util.Scanner;
class Students
{
    int rollNumber;
    String name;
    Students(String name, int rollNumber)
    {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    void display()
    {
        System.out.println(""+this.name+" "+ this.rollNumber);
    }
}

public class Main
{
    public static void main(String[] args) 
    {
        Students[] stArray = new Students[3];
        // System.out.println(s1.name);    
        // System.out.println(s1.name);
        
        Scanner sc = new Scanner(System.in);

        
        
        for(int i=0; i<3;i++)
            {
                System.out.println("Enter name: ");
                String name = sc.nextLine();
                System.out.println("Enter roll");
                int roll = sc.nextInt();
                sc.nextLine();
                stArray[i] = new Students(name, roll);
            }



        for(int i=0; i<3;i++)
        {
            stArray[i].display();
        }
        


    }
}