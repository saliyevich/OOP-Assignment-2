public class Cat extends Pet{
    private final int sleepHours;

    // Constructor
    public Cat(String name, int age,
               int sleepHours,
               int vaccinationCount,
               boolean hasAllergies,
               String lastCheckup,
               Owner owner){
        super(name, age, vaccinationCount,hasAllergies, lastCheckup, owner);
        if (sleepHours < 0 || sleepHours > 24){
            throw new
                    IllegalArgumentException("Sleep hours must be between 0 and 24");
        }
        this.sleepHours = sleepHours;
    }

    // Getter

    public int getSleepHours() {
        return sleepHours;
    }

    // Action

    public void feed(double amount) {
        validateFoodAmount(amount);
        System.out.println("Cat received " + amount + " grams of food");
    }

    public void sleep(){
        System.out.println("Cat is sleeping" +
                "\nSleep hours: " + sleepHours);
    }

    public void stroke(){
        System.out.println("The cat is purring");
    }

    //Override
    @Override
    public void makeSound(){
        super.makeSound();
        System.out.println("Meow!");
    }

    @Override
    public double getDailyFood(){
        return 200.0;
    }

    @Override
    public String toString(){
        return super.toString() +
                "\nSleep Hours: " + sleepHours;
    }
}
