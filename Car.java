public class Car {
    private String name;
    private double consumption;
    private double tankCapacity=50;
    private double fuelLevel;


    public String getName(){
        return name;
    }


    public void setName(String n){
        name=n;
    }


    public double getConsumption(){
        return consumption;
    }


    public void setConsumption(double c){
        consumption=c;
    }


    public double getfuelLevel(){
        return fuelLevel;
    }


    public void printFuel(){
        System.out.println("  Ta litra pou yparxoun sthn dejamenh einai:" + fuelLevel);
    }



    //YPERFWRTOMENH
    public void fillUp(){
        double gem;
        gem=tankCapacity-fuelLevel;
        System.out.println("H posothta pou xreiazetai gia na gemisei einai:"+gem);
        fuelLevel=tankCapacity;
    }


    public void fillUp(double litra){
        double add;

        if(fuelLevel+litra>tankCapacity) {
            add= tankCapacity-fuelLevel;
            fuelLevel = tankCapacity;
            System.out.println("Ta litra pou prostethhkan einai:"+add);
        }
        else{
            fuelLevel+=litra;
            System.out.println("Ta litra pou prostethhkan einai:"+litra);
        }
    }

    public void takeTrip(double apostash){
        double need;
        need=(apostash/100)*consumption;

        if(fuelLevel>need){
            fuelLevel-=need;
            System.out.println("To taxidie pragmatopoihthhke kai h apostash htan:"+apostash);
            System.out.println("H posothta venzinhs pou apomenei einai:"+fuelLevel);

            if(fuelLevel<(0.1 * tankCapacity)){
                System.out.println("H venzinh einai katw apo to 10% thw xwrhtikothtaw thw dejamenhs");
            }
        }
        else{
            double maxapo;
            maxapo=(fuelLevel*100)/consumption;
            fuelLevel=0;

            System.out.println("H venzinh den einai arketh");
            System.out.println("H apostash pou dianhthhke einai:"+maxapo);
        }
    }
}
