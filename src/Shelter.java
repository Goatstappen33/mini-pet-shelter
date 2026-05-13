public class Shelter {

    private Animal[] animals;
    private int count;
    boolean found=false;
    public Shelter(int capacity) {
        animals = new Animal[capacity];
        count = 0;
    }

    public void addAnimal(Animal animal) {
        if (count < animals.length) {
            animals[count] = animal;
            count++;
        } else {
            System.out.println("Shelter is full");
        }
    }

    public void listAnimals() {

        for(int i = 0;i<animals.length;i++) {
            System.out.println(animals[i]);
            System.out.println(animals[i].makeSound());
        }

    }

    public void adoptAnimal(String name) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (animals[i].getName().equals(name)) {
                found = true;

                if (animals[i].isAdopted()) {
                    System.out.println("Animal is already adopted");
                } else {
                    animals[i].adopt();
                    System.out.println("Animal adopted");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Animal not found");
        }
    }
}