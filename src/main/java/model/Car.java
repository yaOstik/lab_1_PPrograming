package main.java.model;

public class Car {
    private String VINcode;
    private String mark;
    private String model;
    private int year;
    private Client owner;
    private CorporateClient corporateClient;

    public Car (String VINcode, String mark, String model, int year, Client owner) {
        if (VINcode == null || VINcode.isBlank()){
            throw new IllegalArgumentException("Він код вказаний некоректо");
        }
        this.VINcode = VINcode;
        if (mark == null || mark.isBlank()){
            throw new IllegalArgumentException("Марка вказана невірнго");
        }
        this.mark = mark;
        if (model == null || model.isBlank()){
            throw new IllegalArgumentException("Модель вказана невірно");
        }
        this.model = model;
        if (year < 1886 || year > 2026){
            throw new IllegalArgumentException("Неправильо введено рік випуску");
        }
        this.year = year;
        if (owner == null){
            throw new IllegalArgumentException("Неправильнл вказаний володар");
        }
        this.owner = owner;
    }
    public Car (String VINcode, String mark, String model, int year, CorporateClient corporateClient) {
        if (VINcode == null || VINcode.isBlank()){
            throw new IllegalArgumentException("Він код вказаний некоректо");
        }
        this.VINcode = VINcode;
        if (mark == null || mark.isBlank()){
            throw new IllegalArgumentException("Марка вказана невірнго");
        }
        this.mark = mark;
        if (model == null || model.isBlank()){
            throw new IllegalArgumentException("Модель вказана невірно");
        }
        this.model = model;
        if (year < 1886 || year > 2026){
            throw new IllegalArgumentException("Неправильо введено рік випуску");
        }
        this.year = year;
        if (corporateClient == null){
            throw new IllegalArgumentException("Неправильнл вказаний володар");
        }
        this.corporateClient = corporateClient;
    }
    public String getVINcode() {
        return VINcode;
    }
    public String getMark() {
        return mark;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public Client getOwner() {
        return owner;
    }
    public CorporateClient getCorporateClient(){
        return corporateClient;
    }

    @Override
    public String toString() {
        return "Машина:" + mark + " " + model + ", Номер:" + VINcode + ", Рік:" + year + ", " + owner + corporateClient;
    }
}
