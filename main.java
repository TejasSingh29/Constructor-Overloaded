class Laptop {
   
    String brand;
    String model;
    double price;
    int ramSize;

    
    Laptop() {
        brand = "Unknown";
        model = "Generic Model";
        price = 0.0;
        ramSize = 4; 
    }

    
    Laptop(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 0.0; 
        this.ramSize = 4; 
    }

    
    Laptop(String brand, String model, double price, int ramSize) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.ramSize = ramSize;
    }

    
    void displayDetails() {
        System.out.println("Brand   : " + brand);
        System.out.println("Model   : " + model);
        System.out.println("Price   : $" + price);
        System.out.println("RAM     : " + ramSize + " GB");
        
    }

    
    public static void main(String[] args) {
       
        Laptop laptop1 = new Laptop(); 
        Laptop laptop2 = new Laptop("Dell", "Inspiron"); 
        Laptop laptop3 = new Laptop("Apple", "MacBook Air", 99999.99, 16); 

        
        System.out.println("Laptop 1 Details:");
        laptop1.displayDetails();

        System.out.println("Laptop 2 Details:");
        laptop2.displayDetails();

        System.out.println("Laptop 3 Details:");
        laptop3.displayDetails();
    }
}

