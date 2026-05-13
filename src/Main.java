import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        Shelter shelter = new Shelter(10);
        boolean running = true;

        while (running) {
            System.out.println("1- Add Dog");
            System.out.println("2- Add Cat");
            System.out.println("3- List Animals");
            System.out.println("4- Adopt Animal");
            System.out.println("5- Exit");

            int x = input.nextInt();
            input.nextLine();

            if (x == 1) {
                System.out.print("Name: ");
                String name = input.nextLine();

                System.out.print("Age: ");
                int age = input.nextInt();
                input.nextLine();

                System.out.print("Breed: ");
                String breed = input.nextLine();

                Dog d = new Dog(name, age, breed);
                shelter.addAnimal(d);

            } else if (x == 2) {
                System.out.print("Name: ");
                String name = input.nextLine();

                System.out.print("Age: ");
                int age = input.nextInt();

                System.out.print("Indoor true/false: ");
                boolean indoor = input.nextBoolean();
                input.nextLine();

                Cat c = new Cat(name, age, indoor);
                shelter.addAnimal(c);

            } else if (x == 3) {
                shelter.listAnimals();

            } else if (x == 4) {
                System.out.print("Name to adopt: ");
                String name = input.nextLine();
                shelter.adoptAnimal(name);

            } else if (x == 5) {
                break;

            } else {
                System.out.println("Invalid choice");
            }
        }

    }



}
