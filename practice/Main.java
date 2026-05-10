//OOPs Concept

//Public class
public class Main
{
    //Variables inside the class
    //Instance Variable
    int num = 5;

    //Class Variable/ Static Variable
    static String color = "RED";

    static void fun()
    {
        System.out.println("Hola");
    }

    //main function
    public static void main(String[] args) 
    {
        //Object Creation
        Main myObj = new Main();
        System.out.println(myObj.color);
        System.out.println(myObj.num);
        myObj.fun();
    }
}