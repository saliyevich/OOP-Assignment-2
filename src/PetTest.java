public class PetTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    public static void main(String[] args) {

        Owner owner = new Owner("Ali", "+77001234567");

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

        System.out.println("===== PET TESTS =====");

        // 1. Dog overriding
        check("Dog getDailyFood override",
                dog.getDailyFood() == 500.0);

        // 2. Cat overriding
        check("Cat getDailyFood override",
                cat.getDailyFood() == 200.0);

        // 3. Indirect inheritance
        check("Puppy inherits Pet method",
                puppy.getName().equals("Max"));

        // 4. Puppy own method
        puppy.wean();
        check("Puppy wean method",
                !puppy.isMilkDependent());

        // 5. Composition
        dog.addVaccination("2026-12-29");
        check("MedicalRecord vaccination update",
                dog.getMedicalInfo().contains("Vaccinations: 6"));

        // 6. Aggregation
        check("Shared Owner object",
                dog.getOwner() == cat.getOwner());

        // 7. Boundary case
        Dog youngDog = new Dog(
                "Baby", 0, 0,
                0, false, "2026-12-01", owner
        );

        check("Boundary age and energy level",
                youngDog.getAge() == 0 &&
                        youngDog.getEnergyLevel() == 0);

        // 8. Invalid age
        boolean invalidAgeCaught = false;

        try {
            new Dog(
                    "Invalid", -1, 5,
                    1, false, "2026-12-01", owner
            );
        } catch (IllegalArgumentException e) {
            invalidAgeCaught = true;
        }

        check("Invalid age exception",
                invalidAgeCaught);

        // 9. Invalid energy level
        boolean invalidEnergyCaught = false;

        try {
            new Dog(
                    "Invalid", 2, 11,
                    1, false, "2026-12-01", owner
            );
        } catch (IllegalArgumentException e) {
            invalidEnergyCaught = true;
        }

        check("Invalid energy level exception",
                invalidEnergyCaught);

        // 10. Owner change
        owner.setName("Beybit");

        check("Owner change visible to both pets",
                dog.getOwner().getName().equals("Beybit") &&
                        cat.getOwner().getName().equals("Beybit"));

        // Results
        System.out.println("\n===== TEST RESULTS =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));

        if (failed == 0) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED!");
        }
    }
}
