package inheritance;

public class developer extends employer {

    @Override
    public void student(){
        System.out.println("I need 50000");
    }

    int leave = 2;

    public void faculty(){
        System.out.println("20% hike my employer salary: "+ (salary+salary*20/100));
        System.out.println("i need leave for "+leave+" days");
    }
    public static void main(String[] args) {
        developer dev = new developer();
        dev.student();
        dev.faculty();
    }
}
