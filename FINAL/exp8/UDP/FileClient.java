
import java.net.*;
import java.util.*;

class FileClient {
    public static void main(String args[]) throws Exception {

        DatagramSocket s = new DatagramSocket();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter filename:");
        String filename = sc.nextLine();

        byte b[] = filename.getBytes();

        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket dp = new DatagramPacket(b, b.length, ip, 5000);
        s.send(dp);

        byte rb[] = new byte[4096];

        DatagramPacket rp = new DatagramPacket(rb, rb.length);
        s.receive(rp);

        String result = new String(rp.getData(), 0, rp.getLength());

        System.out.println(result);

        s.close();
    }
}
