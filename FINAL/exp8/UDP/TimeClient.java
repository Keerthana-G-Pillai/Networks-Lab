import java.net.*;
import java.util.*;
import java.io.*;

class TimeClient{
    public static void main(String args[])throws Exception {
        Scanner sc =new Scanner(System.in);
        DatagramSocket s =new DatagramSocket();
        String msg="TIME";
        byte b []=msg.getBytes();
        InetAddress ip = InetAddress.getByName("localhost");
        DatagramPacket dp =new DatagramPacket(b,b.length,ip,9000);
        s.send(dp);
        
        byte rb []=new byte[1024];
        DatagramPacket rp =new DatagramPacket(rb,rb.length);
        s.receive(rp);
        String result=new String(rp.getData(),0,rp.getLength());
        System.out.println("current time is:"+result);
        s.close();
        sc.close();
    }
}
