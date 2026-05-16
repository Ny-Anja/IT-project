package myFTP;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
public class Server {
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	
	public static void main(String[] args) {
		int Port1=6777;
		int Port2=6778;
		ServerSocket ss1 = null;
		try {
			ss1 = new ServerSocket(Port1);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		while(true) {
			try {
			
			System.out.println("Waiting for connection...");
			Socket s1=ss1.accept();
			if(s1.isConnected()) {
			DataInputStream din=new DataInputStream(s1.getInputStream());
			DataOutputStream dout=new DataOutputStream(s1.getOutputStream());
			System.out.println("Connected with "+s1.getInetAddress());
			Thread t=new ClientHandler1( s1, din, dout);
			t.start();
			}}
			catch (Exception e){  
                e.printStackTrace();
	}
	}
		
		

}}
