package Q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];
        String[] petType = new String[100];
        Dog[] dogs = new Dog[100];
        Cat[] cats = new Cat[100];
        int dogCount = 0;
        int catCount = 0;
        int count = 0;

        while(true){
            System.out.print("Enter name or Stop");
            String name = scanner.nextLine();

            if(name.equals("Stop")){
                break;
            }

            System.out.print("Enter type (c or d)");
            char type = scanner.nextLine().charAt(0);

            if(type == 'c'){
                Cat cat = new Cat();
                cat.setName(name);

                System.out.println("Enter coat color:");
                String color = scanner.nextLine();
                cat.setCoatColor(color);

                pets[count] = cat;
                petType[count] = "Cat";
            }else{
                Dog dog = new Dog();
                dog.setName(name);

                System.out.print("Enter weight:");
                double weight = scanner.nextDouble();
                scanner.nextLine();
                dog.setWeight(weight);


                pets[count] = dog;
                petType[count] = "Dog";

                dogs[dogCount] =dog;
                dogCount++;
            }
            count++;
        }

        while(true){
            System.out.println("1.add cat");
            System.out.println("2.add dog");
            System.out.println("3.remove cat");
            System.out.println("4.remove dog");
            System.out.println("0.quit");

            System.out.println("enter choice");
            int choice =scanner.nextInt();
            scanner.nextLine();

            if(choice == 0)
                break;

            switch(choice){
                case 1:
                    System.out.println("Name");
                    String catName = scanner.nextLine();

                    System.out.println("coat color:");
                    String color =scanner.nextLine();

                    Cat cat = new Cat();
                    cat.setName(catName);
                    cat.setCoatColor(color);

                    pets[count] =cat;
                    cats[catCount] = cat;

                    count++;
                    catCount++;

                    break;
                case 2:
                    System.out.println("name");
                    String dogName = scanner.nextLine();

                    System.out.println("weight");
                    double w =scanner.nextDouble();
                    scanner.nextLine();

                    Dog dog = new Dog();
                    dog.setName(dogName);
                    dog.setWeight(w);

                    pets[count] = dog;
                    dogs[dogCount] =dog;

                    count++;
                    dogCount++;

                    break;
                case 3:
                    System.out.print("Enter cat name: ");
                    String rc = scanner.nextLine();

                    for (int i=0; i<count; i++) {
                        if (pets[i] instanceof Cat && pets[i].getName().equals(rc)) {

                            for (int j=i; j<count-1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            count--;
                            break;
                        }
                    }

                    for (int i=0; i<catCount; i++) {
                        if (cats[i].getName().equals(rc)) {
                            for (int j=i; j<catCount-1; j++) {
                                cats[j] = cats[j + 1];
                            }
                            catCount--;
                            break;
                        }
                    }

                    System.out.println("Cat removed.");
                    break;
                case 4: // Remove Dog
                    System.out.print("Enter dog name: ");
                    String rd = scanner.nextLine();

                    // remove from pets
                    for (int i=0; i<count; i++) {
                        if (pets[i] instanceof Dog && pets[i].getName().equals(rd)) {

                            for (int j=i; j<count-1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            count--;
                            break;
                        }
                    }
                    for (int i=0; i<dogCount; i++) {
                        if (dogs[i].getName().equals(rd)) {
                            for (int j=i; j<dogCount-1; j++) {
                                dogs[j] = dogs[j + 1];
                            }
                            dogCount--;
                            break;
                        }
                    }
                    System.out.println("dog removed.");
                    break;
                default:
                    System.out.println("invalid choice");


            }
        }

        System.out.println("Pet List");
        for(int i=0; i<count; i++){
            System.out.println(pets[i].getName()+ " is a " +petType[i]);
        }

        System.out.println("\n____CATS____");
        for(int i=0; i<count; i++){
            if(petType[i].equals("Cat")){
                System.out.println(pets[i].getName());
            }
        }
        System.out.println("\n____DOGS____");
        for(int i=0; i<count; i++){
            if(petType[i].equals("Dog")){
                System.out.println(pets[i].getName());
            }
        }

        if(dogCount > 0){
            double sum = 0;
            double min = dogs[0].getWeight();
            double max = dogs[0].getWeight();

            for (int i = 0; i<dogCount; i++){
                double w = dogs[i].getWeight();
                sum += w;
                if (w<min)
                    min = w;
                if (w>max)
                    max = w;
            }
            double avg = sum/dogCount;
            System.out.println("Avg wight: "+avg);
            System.out.println("Min weight: "+min);
            System.out.println("Max weight: "+max);

        }else{
            System.out.println();
        }

    }


}

