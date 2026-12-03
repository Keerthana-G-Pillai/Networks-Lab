
import java.net.*;
import java.io.*;
import java.util.*;
import java.nio.file.*;
import java.nio.file.attribute.*;

class FileServer {
    public static void main(String args[]) throws Exception {

        DatagramSocket s = new DatagramSocket(5000);

        System.out.println("Server Started...");

        while (true) {
            byte rb[] = new byte[1024];
            DatagramPacket rp = new DatagramPacket(rb, rb.length);
            s.receive(rp);

            String filename = new String(rp.getData(), 0, rp.getLength());
            InetAddress ip = rp.getAddress();
            int port = rp.getPort();

            Thread t = new Thread(() -> {
                try {
                    String result = "Server PID: " + ProcessHandle.current().pid() + "\n";
                    result += "Thread ID: " + Thread.currentThread().getId() + "\n";

                    File f = new File(filename);

                    if (f.exists() && f.isFile()) {

                        result += "File Found\n";
                        result += "Path: " + f.getAbsolutePath() + "\n";
                        result += "File Size: " + f.length() + " bytes\n";

                        String a[] = filename.split("\\.");
                        String ext = a[a.length - 1];
                        result += "Extension: " + ext + "\n";

                        result += "Last Modified: " + new Date(f.lastModified()) + "\n";

                        BasicFileAttributes attr =
                            Files.readAttributes(f.toPath(), BasicFileAttributes.class);

                        result += "Created: " + attr.creationTime() + "\n";

                        Scanner fs = new Scanner(f);

                        while (fs.hasNextLine()) {
                            String line = fs.nextLine();

                            line = line.replace("idk", "I don't know");
                            line = line.replace("brb", "Be right back");
                            line = line.replace("btw", "By the way");
                            line = line.replace("lol", "Laughing out loud");
                            line = line.replace("omg", "Oh my God");

                            result += line + "\n";
                        }

                        fs.close();

                    } else {
                        result += "File Not Found";
                    }

                    byte b[] = result.getBytes();
                    DatagramPacket dp = new DatagramPacket(b, b.length, ip, port);
                    s.send(dp);

                } catch (Exception e) {
                    System.out.println(e);
                }
            });

            t.start();
        }
    }
}
