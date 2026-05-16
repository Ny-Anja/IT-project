package myFTP;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;
public class Client {
	static String ReceivedFilesDirectory="C:\\Users\\Anja\\Desktop\\FTPserverfiles\\ReceivedFiles";
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		String ServerAddress=null;
        String ServerMessage=null; 
        String EnteredUsername=null; 
        String EnteredPassword=null;
        String UserCommand="";
        int port2=0;
		String serverAddress="";
        BufferedReader inFromUser = new BufferedReader(new InputStreamReader(System.in)); 
        System.out.println("Enter Server IPAddress");
        ServerAddress=inFromUser.readLine();
        System.out.println("ServerIP: "+ServerAddress);
        System.out.println("Connecting to server...");
        Socket connectSocket = new Socket(ServerAddress, 6777); 
        System.out.println("connection ok");
        DataOutputStream outToServer = new DataOutputStream(connectSocket.getOutputStream()); 
        DataInputStream inFromServer=new DataInputStream(connectSocket.getInputStream());
        ServerMessage=inFromServer.readUTF();
        System.out.println("SERVER: "+ServerMessage);
        if(ServerMessage.equals("connected")) {
        	System.out.println("Enter Username: ");
        	//get the entered username from user
        	EnteredUsername=inFromUser.readLine();
        	//send the entered username to server
        	outToServer.writeUTF(EnteredUsername);
        	outToServer.flush();
        	//get feedback from server (if username ok or not)
        	ServerMessage=inFromServer.readUTF();
        	System.out.println("SERVER: "+ServerMessage);
        	if(ServerMessage.equals("UsernameOK")) {
        		//prompt user to enter password
        		System.out.println("Enter Password: ");
        		EnteredPassword=inFromUser.readLine();
        		//Send the entered password to server
        		outToServer.writeUTF(EnteredPassword);
        		outToServer.flush();
        		//Get feedback from server (if password ok or not)
        		ServerMessage=inFromServer.readUTF();
        		System.out.println("SERVER: "+ServerMessage);
        		if(ServerMessage.equals("PasswordOK")) {
        			//Print login is successful
        			System.out.println("Welcome! Login Successfully");
        			
        			port2=Integer.parseInt(inFromServer.readUTF());
        			//connectSocket.close();
        			serverAddress=(connectSocket.getInetAddress()).toString();
        			System.out.println("Next connection to: "+port2);
        			while(true) {
        			Socket FileSocket=new Socket("localhost",port2);
        			DataInputStream inFromServer2=new DataInputStream(FileSocket.getInputStream());
        			DataOutputStream outToServer2=new DataOutputStream(FileSocket.getOutputStream());
        			ObjectInputStream Obj=new ObjectInputStream(FileSocket.getInputStream());
        			
        			ServerMessage=inFromServer2.readUTF();
        			System.out.println(ServerMessage);
        			System.out.println("SERVER: "+ServerMessage);
        			UserCommand=inFromUser.readLine();
        			outToServer2.writeUTF(UserCommand);
        			outToServer2.flush();
        			
        			String mydirs[]=(String [])Obj.readObject();
        			for(int i=0;i<mydirs.length;i++)
        			System.out.println(mydirs[i]);
        			
        			System.out.println("Enter your choice: ");
        			UserCommand=inFromUser.readLine();
        			outToServer2.writeUTF(UserCommand);
        			outToServer2.flush();
        			
        			mydirs=(String[])Obj.readObject();
        			for(int i=0;i<mydirs.length;i++)
            		System.out.println(mydirs[i]);
        			System.out.println("Enter your choice: ");
        			UserCommand=inFromUser.readLine();
        			outToServer2.writeUTF(UserCommand);
        			outToServer2.flush();
        			ReceiveFile(UserCommand,FileSocket);
        			
        			}
        			//connectSocket.close();
        		}else {
        			System.out.println("Sorry, incorrect password");
        			//connectSocket.close();
        		}
        	}else {
        		System.out.println("Username not found");
        		//connectSocket.close();
        	}
        }
        
        
	}
	static void ReceiveFile(String filename,Socket s) throws IOException {
    	DataInputStream infromServer=new DataInputStream(s.getInputStream());
    	System.out.println("Receiving "+filename+" from server...");
		byte[] b=new byte[200002];
		FileOutputStream fr=new FileOutputStream(ReceivedFilesDirectory+"\\"+filename);
		infromServer.read(b, 0, b.length);
		fr.write(b, 0,b.length);
		System.out.println("File RECEIVED successfully!");
    }
	}

