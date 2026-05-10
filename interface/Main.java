//Interface
interface Animal
{
    public void animalSound();
    public void sleep();
}

class dog implements Animal
{
    public void animalSound() 
    {
        System.out.println("bhau bhau");
    }

    public void sleep()
    {
        System.out.println("Zzz..");
    }
}


public class Main
{
    public static void main(String[] args) {
        
        dog bruno = new dog();
        bruno.animalSound();
        bruno.sleep();
    }
}