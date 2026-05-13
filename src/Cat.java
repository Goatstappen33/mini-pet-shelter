public class Cat extends Animal {

    private boolean indoor;

    public Cat(String name,int age,boolean indoor){
        super(name,age);
        this.indoor=indoor;
    }

    @Override
    public String makeSound(){
        return "meow";
    }
}
