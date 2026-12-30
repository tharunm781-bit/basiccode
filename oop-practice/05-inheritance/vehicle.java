class vehicle {
    String brand;
    int speed;
    public void displayvehicle(){
        System.out.println("Brand:" + brand);
        System.out.println("Speed:" + speed);

    }
}
    class car extends vehicle{
        String fueltype;
        public static void main(String[] args){
            car mycar = new car();
            mycar.brand="BMW";
            mycar.speed=200;
            mycar.fueltype="Petrol";
            mycar.displayvehicle();
            System.out.println("fueltype:" + mycar.fueltype);
        }
    }
    



    
