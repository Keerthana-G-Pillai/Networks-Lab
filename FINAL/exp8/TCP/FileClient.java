
import java.net.*;
import java.io.*;
import java.util.*;

class FileClient {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("localhost", 5000);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter filename:");
        String filename = sc.nextLine();

        out.writeUTF(filename);

        String result = in.readUTF();

        System.out.println(result);

        s.close();
    }
}
