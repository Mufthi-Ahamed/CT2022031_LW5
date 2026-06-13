package Q2;


import javax.swing.*;
import java.nio.channels.ScatteringByteChannel;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];
        String[] petType = new String[100];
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
                pets[count] = cat;
                petType[count] = "Cat";
            }else{
               Dog dog = new Dog();
               dog.setName(name);
               pets[count] = dog;
               petType[count] = "Dog";
            }
            count++;
        }
        System.out.println("Pet List");
        for(int i=0; i<count; i++){
            System.out.println(pets[i].getName()+ " is a " +petType[i]);
        }
    }
}
