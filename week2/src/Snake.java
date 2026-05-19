public class Snake extends Animal{
    private boolean venomous;

    public Snake(String name, int age, double weight, boolean venomous){
        super(name, age, weight);
        this.venomous = venomous;
    }

    public boolean getVenomous(){
        return venomous;
    }

    public void setVenomous(boolean venomous){
        this.venomous = venomous;
    }

    public void animalDetails(){
        printBasicInfo();
        System.out.println("Venomous: "+venomous);
    }
}