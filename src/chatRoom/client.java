package chatRoom;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client {
    static String username;
    public static void main(String[] args){
        try{
            Scanner scanner = new Scanner(System.in);
            System.out.println("Username: ");
            username = scanner.nextLine();
            System.out.println("Enter IP: ");
            String serverIP = scanner.nextLine();

            Socket socket = new Socket(serverIP, 12345);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String serverMsg;
                    while ((serverMsg = in.readLine()) != null) {
                        System.out.println(serverMsg);
                    }
                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            }).start();
            while (true) {
                String userMsg = scanner.nextLine();
                out.println(username+": "+userMsg);
                if (userMsg.equalsIgnoreCase("/exit")) break;
            }

            socket.close();
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
