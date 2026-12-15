public class Child extends Parent{
    int age ;
    String name;

    public Child(String name,int age) {
        super(name);
        this.age = age;
    }

    @Override
    public void askName() {
        super.askName();
        System.out.println("Child");

    }
}
