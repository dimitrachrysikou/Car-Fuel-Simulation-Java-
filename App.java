public class App {
    public static void main(String[] args){
        Car c=new  Car();

        c.setName("Mercedes");
        c.setConsumption(8.4);
    
        c.fillUp();
        c.printFuel();

        c.takeTrip(120);
        c.printFuel();

        c.fillUp(5);
        c.printFuel();
     
        c.fillUp(20);
        c.printFuel();

        c.takeTrip(600);
        c.printFuel();
    }
}
