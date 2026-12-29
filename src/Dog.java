public class Dog extends Pet{
    private final int energyLevel;

    // Constructor

    public Dog(String name, int age,
               int energyLevel,
               int vaccinationCount,
               boolean hasAllergies,
               String lastCheckup,
               Owner owner){
        super(name, age, vaccinationCount,hasAllergies, lastCheckup, owner);
        if (energyLevel < 0 || energyLevel > 10){
            throw new
                    IllegalArgumentException("Energy level must be between 0 and 10");
        }
        this.energyLevel = energyLevel;
    }

    // Getter

    public int getEnergyLevel() {
        return energyLevel;
    }

    // Action

    public void fetch(String item){
        if(item == null || item.isBlank()){
            throw new
                    IllegalArgumentException("Item cannot be empty");
        }
        System.out.println("Dog brings the " + item);
    }

    public void feed(double amount) {
        validateFoodAmount(amount);
        System.out.println("Dog received " + amount + " grams of food");
    }

    public void play(){
            System.out.println("Dog is playing " +
                    "\nEnergy level: " + energyLevel);
    }

    //Override
    @Override
    public void makeSound(){
        super.makeSound();
        System.out.println("Woof!");
    }

    @Override
    public double getDailyFood(){
        return 500.0;
    }

    @Override
    public String toString(){
        return super.toString() +
                "\nEnergy level: " + energyLevel;
    }

}
