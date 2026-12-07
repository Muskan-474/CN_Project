
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Temperature Conversion Server Started...");
            System.out.println("Waiting for client connection...");

            Socket socket = serverSocket.accept();
            System.out.println("Client Connected!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true);

            String choice;
            while ((choice = input.readLine()) != null) {
                if (choice.equalsIgnoreCase("exit")) {
                    break;
                }

                double temperature = Double.parseDouble(input.readLine());
                double result;

                if (choice.equals("1")) {
                    result = (temperature * 9 / 5) + 32;
                    output.println("Temperature in Fahrenheit: " + result);
                } else if (choice.equals("2")) {
                    result = (temperature - 32) * 5 / 9;
                    output.println("Temperature in Celsius: " + result);
                } else {
                    output.println("Invalid choice!");
                }
            }

            socket.close();
            serverSocket.close();
            System.out.println("Server Closed.");

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
