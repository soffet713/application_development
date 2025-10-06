import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

    /* declare local string variables inside the main() method - cpu, ram, storage and card*/
	    String cpu;
        String ram;
        String storage;
        String card;
        /* Use Scanner class to accept input for cpu variable from the user with nextLine() method*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter CPU");
        cpu = scanner.nextLine();
        /* Similarly, accept inputs for ram, storage and graphics card.*/
        System.out.println("Enter RAM");
        ram = scanner.nextLine();
        System.out.println("Enter Storage");
        storage = scanner.nextLine();
        System.out.println("Enter Graphics Card");
        card = scanner.nextLine();
        /* Add the attributes to myPC which is  the new object of the Assembler class with the setter methods in Builder class.*/

            Assembler myPC = new Assembler.Builder()
                    .setCpu(cpu)
                    .setRam(ram)
                    .setStorage(storage)
                    .setGraphicsCard(card)
                    .build();

            System.out.println("Your chosen PC Configuration:");
            /* Print the attributes of myPC by calling the getter methods.*/
        System.out.printf("CPU: %s%nRAM: %s%nStorage: %s%nGraphics Card: %s%n",
                myPC.getCpu(),myPC.getRam(),myPC.getStorage(),myPC.getGraphicsCard());

        }
}
