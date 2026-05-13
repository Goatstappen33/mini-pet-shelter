public abstract class Animal{

    private String name;
    private int age;
    private boolean adopted;

    public Animal(String name, int age){
        this.name=name;
        this.age=age;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public boolean isAdopted(){
        return adopted;
    }
    public void adopt(){
        adopted=true;
    }
    public abstract String makeSound();
    public String toString(){
        return getName() + " - "  + getAge();
    }

}