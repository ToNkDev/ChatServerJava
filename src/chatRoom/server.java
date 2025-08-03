package chatRoom;
import java.io.*;
import java.net.*;
import java.util.*;

public class server {
    private static int PORT = 12345;
    private static Set<PrintWriter> clientWriters = new HashSet<>();
    private static class ClientHandler extends Thread{
        private Socket socket;
        private PrintWriter out;
        public ClientHandler(Socket s){
            this.socket = s;
        }
        public void run(){
            try{
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(),true);
                synchronized (clientWriters){
                    clientWriters.add(out);
                }
                String message;
                while ((message = in.readLine())!= null){
                    for(PrintWriter writer : clientWriters){
                        writer.println(message);
                    }
                }
            } catch (IOException e) {
                System.out.println("User disconnected");
                throw new RuntimeException(e);
            } finally {
                synchronized (clientWriters){
                    clientWriters.remove(out);
                }
            }
        }
    }
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server started on port: "+PORT);
        while (true){
            Socket clientSocket = serverSocket.accept();
            new ClientHandler(clientSocket).start();
        }
    }
}
