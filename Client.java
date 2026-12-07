
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to Temperature Server!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n--- Temperature Conversion ---");
                System.out.println("1. Celsius to Fahrenheit");
                System.out.println("2. Fahrenheit to Celsius");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                if (choice == 3) {
                    output.println("exit");
                    System.out.println("Disconnected from server.");
                    break;
                }

                if (choice != 1 && choice != 2) {
                    System.out.println("Invalid choice! Try again.");
                    continue;
                }

                System.out.print("Enter temperature: ");
                double temperature = sc.nextDouble();

                output.println(choice);
                output.println(temperature);

                System.out.println(input.readLine());
            }

            sc.close();
            socket.close();

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
