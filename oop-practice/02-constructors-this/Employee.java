class Employee{
    String name;
    String role;
    int salary;
    Employee(String name, String role, int salary){
        this.name = name;
        this.role = role;
        this.salary = salary;
    }
    public static void main(String[] args){
        Employee emp1 = new Employee("Tharun", "Developer", 90000);
        Employee emp2 = new Employee("vaishnavi","data analyst",80000);
        System.out.println(emp1.name);
        System.out.println(emp1.role);
        System.out.println(emp1.salary);
        System.out.println(emp2.name);
        System.out.println(emp2.role);
        System.out.println(emp2.salary);

    }
}