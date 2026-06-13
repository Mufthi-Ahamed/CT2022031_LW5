package Q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];
        String[] petType = new String[100];
        Dog[] dogs = new Dog[100];
        int dogCount = 0;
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

