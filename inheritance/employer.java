package inheritance;

public class employer {
        int salary = 30000;
        public void student(){
            System.out.println("Basic Salary for my employees: " + salary);
        }
    public static void main(String[] args) {
        employer emp = new employer();
        emp.student();
    }
}