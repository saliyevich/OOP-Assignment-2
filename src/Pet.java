public class Pet {
    private static int nextId = 1;
    private final int id;
    private String name;
    private int age;
    private final MedicalRecord medicalRecord;
    private Owner owner;

    // Constructor

    public Pet(String name, int age,
               int vaccinationCount,
               boolean hasAllergies,
               String lastCheckup,
               Owner owner){
        setName(name);
        setAge(age);
        setOwner(owner);

        this.medicalRecord = new MedicalRecord(vaccinationCount, hasAllergies, lastCheckup);
        this.id = nextId++;

    }

    // Getter

    public String getName() {return name;}

    public int getAge() {return age;}

    public int getId() {return id;}

    public String getMedicalInfo() {return medicalRecord.describe();}

    public Owner getOwner() {return owner;}

    public double getDailyFood(){
        return 0.0;
    }
    // Setter

    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new
                    IllegalArgumentException("Please write correct name");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0){
            throw new
                    IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }

    public void setOwner(Owner owner) {
        if (owner == null){
            throw new
                    IllegalArgumentException("Owner cannot be null");
        }
        this.owner = owner;
    }

    // Action

    public void addVaccination(String date){
        medicalRecord.addVaccination(date);
    }

    protected void validateFoodAmount(double amount){
       if (amount <= 0){
           throw new IllegalArgumentException("Food amount must be positive");
       }
    }

    public void makeSound() {
        System.out.println("Animal makes a sound");
    }

    @Override
    public String toString(){
        return  "Id: " + id +
                "\nName: " + name +
                "\nAge: " + age +
                "\nOwner: " + owner +
                "\nMedical information: " + getMedicalInfo();
    }


}
