
public class Main {
    public static void main(String[] args) {

        // 1. Create one shared Owner
        Owner owner = new Owner("Ali", "+77001234567");

        // 2. Create Dog, Cat and Puppy
        Dog dog = new Dog(
                "Rex", 3, 8,
                5, false, "2026-10-15", owner
        );

        Cat cat = new Cat(
                "Luna", 2, 12,
                3, true, "2026-11-20", owner
        );

        Puppy puppy = new Puppy(
                "Max", 1, 10, true,
                2, false, "2026-12-01", owner
        );

        // 3. Dog methods
        System.out.println("===== DOG =====");
        dog.makeSound();
        dog.fetch("ball");
        dog.play();
        dog.feed(500);
        System.out.println("Daily food: " + dog.getDailyFood());

        // 4. Cat methods
        System.out.println("\n===== CAT =====");
        cat.makeSound();
        cat.sleep();
        cat.stroke();
        cat.feed(200);
        System.out.println("Daily food: " + cat.getDailyFood());

        // 5. Puppy methods
        System.out.println("\n===== PUPPY =====");
        puppy.makeSound();
        puppy.play();
        puppy.wean();
        System.out.println("Milk dependent: " +
                puppy.isMilkDependent());

        // 6. Print objects using toString()
        System.out.println("\n===== ANIMAL INFORMATION =====");
        System.out.println(dog);
        System.out.println("==============================");
        System.out.println(cat);
        System.out.println("==============================");
        System.out.println(puppy);

        // 7. Composition: MedicalRecord
        System.out.println("\n===== COMPOSITION =====");
        System.out.println("Dog medical information:");
        System.out.println(dog.getMedicalInfo());

        dog.addVaccination("2026-12-29");

        System.out.println("After vaccination:");
        System.out.println(dog.getMedicalInfo());

        // 8. Aggregation: shared Owner
        System.out.println("\n===== AGGREGATION =====");
        System.out.println("Dog owner: " +
                dog.getOwner().getName());

        System.out.println("Cat owner: " +
                cat.getOwner().getName());

        owner.setName("Beybit");

        System.out.println("After changing owner's name:");
        System.out.println("Dog owner: " +
                dog.getOwner().getName());

        System.out.println("Cat owner: " +
                cat.getOwner().getName());

        // 9. Exception handling
        System.out.println("\n===== EXCEPTION HANDLING =====");

        try {
            Dog invalidDog = new Dog(
                    "Bad Dog", -2, 5,
                    1, false, "2026-12-01", owner
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " +
                    e.getMessage());
        }
    }
}
