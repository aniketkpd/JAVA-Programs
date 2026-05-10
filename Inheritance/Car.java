class Vehicle
{
    //instance variable
    protected String brand = "Ford";

    //instance method
    public void honk()
    {   
        System.out.println("Tuut, tuut!");
    }
}

class Car extends Vehicle
{
    //instance variable
    private String modelName = "Mustang";

    //main
    public static void main(String[] args) 
    {
        Car car = new Car();
        System.out.println(car.brand);
        System.out.println(car.modelName);
        car.honk();
    }
}