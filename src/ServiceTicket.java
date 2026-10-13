public class ServiceTicket {
    private Car car;
    private String description;
    private double price;
    private boolean isCompleated;

    public Car getCar() {
        return car;
    }
    public String getDescription(){
        return description;
    }
    public double getPrice(){
        return price;
    }
    public boolean getIsCompleated(){
        return isCompleated;
    }


    public ServiceTicket(Car car, String description, double price){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;

        if (description == null || description.isBlank()){
            throw new IllegalArgumentException("Не правильно введені правки");
        }
        this.description = description;

        if (price<0){
            throw new IllegalArgumentException("Не правильно введена ціна");
        }
        this.price = price;

        this.isCompleated = false;
    }
    public void  completeTicket() {
        this.isCompleated = true;
    }
    @Override
    public String toString(){
        return "Статус роботи: " + car + ", Тип роботи:" + description + ", Ціна:" + price + ", " + isCompleated;
    }
    public void salePrice() {
        if (this.price>=150000){
           this.price = this.price * 0.8;
        }
    }
}