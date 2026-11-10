package main.java.model;

public class Staff {
    private String name;
    private String surname;
    private String phoneNumber;
    private MasterTier tier;
    private boolean isBusy;

    public String getName() {
        return name;
    }
    public String getSurname() {
        return surname;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public MasterTier getTier() {
        return tier;
    }

    public boolean getIsBusy() {
        return isBusy;
    }

    public Staff(String name, String surname, String phoneNumber, MasterTier tier, boolean isBusy) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Surname cannot be null or empty");
        }
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        if (tier == null) {
            throw new IllegalArgumentException("Tier cannot be null or empty");
        }
        this.name = name;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.tier = tier;
        this.isBusy=isBusy;
    }
    public boolean isBusy(){
        return isBusy;
    }
    public void setBusy(boolean busy) {
        this.isBusy = busy;
    }
    @Override
    public String toString(){
        return "Neme of master: " + name + " " + surname + " phone number: " + phoneNumber + "tier: " + tier + " is beasy?: " + isBusy;
    }


}