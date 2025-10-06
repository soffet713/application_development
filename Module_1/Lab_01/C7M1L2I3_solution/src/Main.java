import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String cpu;
        String ram;
        String storage;
        String card;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter CPU");
        cpu = scanner.nextLine();
        System.out.println("Enter RAM");
        ram = scanner.nextLine();
        System.out.println("Enter Storage");
        storage = scanner.nextLine();
        System.out.println("Enter Graphics card");
        card = scanner.nextLine();
        Assembler myPC = new Assembler.Builder()
                .setCpu(cpu)
                .setRam(ram)
                .setStorage(storage)
                .setGraphicsCard(card)
                .build();

        System.out.println("Your chosen PC Configuration:");
        System.out.println("CPU: " + myPC.getCpu());
        System.out.println("RAM: " + myPC.getRam());
        System.out.println("Storage: " + myPC.getStorage());
        System.out.println("Graphics Card: " + myPC.getGraphicsCard());
    }
}
