public class Phone {
    String brand;
    String model;
    int price;

    {
        IO.println("Phone Created");
    }

    Phone(String brand){
        this.brand = brand;
    }

    Phone(String brand,String model){
        this(brand);
        this.model = model;
    }
    Phone(String brand,String model, int price){
        this(brand,model);
        this.price = price;
    }

    void print(){
        String model = this.model;

        if (model == null){
            model = "UNKNOWN";
        }
        System.out.printf("%-8s %-12s $%,d%n",this.brand,this.model,this.price);

    }
}
