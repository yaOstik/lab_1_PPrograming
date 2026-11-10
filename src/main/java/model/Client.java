package main.java.model;

public class Client {

    private String phoneNumber;
    private String name;
    private String surname;

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Client(String phoneNumber, String name, String surname) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Невірний номер телефону");
        }
        this.phoneNumber = phoneNumber;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Невірне Імя");
        }
        this.name = name;
        if (surname == null || surname.isBlank()) {
            throw new IllegalArgumentException("Нвірне прізвище");
        }
        this.surname = surname;
    }

    @Override
    public String toString() {
        return "Клієнт:" + name + " " + surname + ", тел: " + phoneNumber ;
    }
}
