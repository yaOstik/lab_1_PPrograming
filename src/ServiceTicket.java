public class ServiceTicket {
    private Car car;
    private Parts part;
    private Staff master;
    private double price;
    private boolean isCompleated;

    public Car getCar() {
        return car;
    }
    public double getPrice(){
        return price;
    }
    public boolean getIsCompleated(){
        return isCompleated;
    }
    public Parts getPart(){
        return part;
    }
    public Staff getMaster(){
        return master;
    }


    public ServiceTicket(Car car, double price, Staff master, Parts part){
        if (car == null){
            throw new IllegalArgumentException("Не правильно введена машина");
        }
        this.car = car;

        if (price<0){
            throw new IllegalArgumentException("Не правильно введена ціна");
        }
        this.price = price;

        this.isCompleated = false;

        if (master == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.master = master;
        this.master.setBusy(false);
        if (part == null){
            throw new IllegalArgumentException("Master cant be null");
        }
        this.part = part;
         if(master.isBusy()){
             throw new IllegalArgumentException("Master is already busy");
         }
    }
    public void  completeTicket() {
        this.isCompleated = true;
        if (isCompleated == false){
            master.setBusy(true);
        }
        else{
        master.setBusy(false);
        }
    }
    @Override
    public String toString(){
        return "Work status: " + car + ", part:" + part + ", Price:" + price + ", " + "Master: " + master + "is compleated: " + isCompleated;
    }
    public void salePrice() {
        if (this.price>=150000){
           this.price = this.price * 0.8;
        }
    }
}