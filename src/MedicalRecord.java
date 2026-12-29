public class MedicalRecord {

    // Fields

    private int vaccinationCount;
    private boolean hasAllergies;
    private String lastCheckup;

    // Constructor

    public MedicalRecord(int vaccinationCount,
                         boolean hasAllergies,
                         String lastCheckup) {

        if (vaccinationCount < 0) {
            throw new IllegalArgumentException("Invalid vaccination count");
        }

        if (lastCheckup == null || lastCheckup.isBlank()) {
            throw new IllegalArgumentException("Invalid checkup date");
        }

        this.vaccinationCount = vaccinationCount;
        this.hasAllergies = hasAllergies;
        this.lastCheckup = lastCheckup;
    }

    // Getter

    public int getVaccinationCount() {
        return vaccinationCount;
    }

    public boolean hasAllergies() {
        return hasAllergies;
    }

    public String getLastCheckup() {
        return lastCheckup;
    }

    // Action

    public String describe() {
        return "Vaccinations: " + vaccinationCount +
                ", Allergies: " + hasAllergies +
                ", Last checkup: " + lastCheckup;
    }

    public void addVaccination(String lastCheckup){
        if (lastCheckup == null || lastCheckup.isBlank()) {
            throw new IllegalArgumentException("Invalid checkup date");
        }
        else{
        vaccinationCount++;
        this.lastCheckup = lastCheckup;
        }
    }


}