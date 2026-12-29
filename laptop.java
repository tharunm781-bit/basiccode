class laptop {// creating class laptop
    String brand;// declaring two variables brand and price
    int price;

    laptop(String b, int p) {// creating a constructor which takes two parameters b and p 
    // and assigns them to the brand and price variables respectively
        brand = b;
        price = p;
    }
    public static void main ( String[] args){//creating main method
        laptop l11 = new laptop("hpomen",70000);// creating an instance of the laptop class called l11 
        // and passing values "hpomen" and 70000 to the constructor
        laptop l12 = new laptop("lenovo",85000);
        System.out.println(l11.brand);//printing the both brand 
        // and price of l11 and l12 to the console
        System.out.println(l11.price);
        System.out.println(l12.brand);
        System.out.println(l12.price);
    }
}
