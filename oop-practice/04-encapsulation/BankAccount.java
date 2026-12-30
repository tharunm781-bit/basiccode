   class BankAccount {
    private int balance;
  public int  getbalance(){
    return balance;
    }
    public void setbalance(int balance){
        if(balance>0){
            this.balance = balance;
            System.out.println("Balance updated successfully");
        }
            else{
                System.out.println("Balance cannot be negative");
    
             }
        }

        
        public static void main(String[] args){
            BankAccount b1 = new BankAccount();
            b1.setbalance(10000);
            b1.setbalance(-500);
            System.out.println("Balance: " + b1.getbalance());

        }
        
    


}
