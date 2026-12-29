public class Puppy extends Dog {
    private boolean milkDependent;

    public Puppy(String name, int age,
                 int energyLevel,
                 boolean milkDependent,
                 int vaccinationCount,
                 boolean hasAllergies,
                 String lastCheckup,
                 Owner owner){
        super(name, age, energyLevel, vaccinationCount, hasAllergies, lastCheckup, owner);

        this.milkDependent = milkDependent;
    }

    // Getter
    public boolean isMilkDependent (){
        return milkDependent;
    }

    // Action
    public void wean(){
        if (milkDependent){
            milkDependent = false;
            System.out.println("Puppy has been weaned successfully");
        }
        else{
            System.out.println("Puppy is already not dependent");
        }
    }

    @Override
    public void play(){
        System.out.println("Puppy is playing " +
                "\nEnergy level: " + getEnergyLevel());
    }

    @Override
    public String toString(){
        return super.toString() +
                "\nMilk dependent: " + milkDependent;
    }
}
