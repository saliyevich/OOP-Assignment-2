public class Dog extends Pet{
    private final String breed;

    // Constructor

    public Dog(String name, int age,
               String breed,
               int vaccinationCount,
               boolean hasAllergies,
               String lastCheckup,
               Owner owner){
        super(name, age, vaccinationCount,hasAllergies, lastCheckup, owner);
        if (breed == null || breed.isBlank()){
            throw new
                    IllegalArgumentException("Breed cannot be empty");
        }
        this.breed = breed;
    }

    // Getter

    public String getBreed() {
        return breed;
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

    //Override
    @Override
    public void makeSound(){
        System.out.println("Woof!");
    }

    @Override
    public double getDailyFood(){
        return 500.0;
    }

    @Override
    public String toString(){
        return super.toString() +
                "\nBreed: " + breed;
    }

}
