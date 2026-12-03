import java.net.*;
import java.util.*;
import java.io.*;
public class TimeServer {
    public static void main(String args[]) throws Exception{
        DatagramSocket s=new DatagramSocket(9000);
        while(true){
            byte rb []=new byte[1024];
            DatagramPacket rp =new DatagramPacket(rb,rb.length);
            s.receive(rp);
            String msg=new String(rp.getData(),0,rp.getLength());
            InetAddress ip =rp.getAddress();
            int port=rp.getPort();
            Thread t =new Thread(()->{
                try{
                    String time=new Date().toString();
                    byte b []=time.getBytes();
                    DatagramPacket dp =new DatagramPacket(b,b.length,ip,port);
                    s.send(dp);
                }
                catch(Exception e){

                }
                
            });
            t.start();}
            

    }
}

