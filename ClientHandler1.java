package myFTP;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ClientHandler1 extends Thread{
	static String DirectoryToUserInfo="C:\\Users\\Anja\\Desktop\\FTPserverfiles\\User.txt"; //File1
	Socket s1;
	DataInputStream din;
	DataOutputStream dout;
	int Port2=6778;
	public ClientHandler1(Socket s1,DataInputStream din,DataOutputStream dout){
		this.s1=s1;
		this.din=din;
		this.dout=dout;
	}
	public void run() {
		String EnteredUsername,Enteredpassword;
		System.out.println("Connected with "+s1.getInetAddress());
		try {
		//Inform the connectedclient
				dout.writeUTF("connected");
				dout.flush();
				//get the username from client
				EnteredUsername=din.readUTF();
				System.out.println("CLIENT:"+EnteredUsername);
				if(CheckUsername(EnteredUsername)) {
					System.out.println(EnteredUsername+" found in list");
					//Inform the client that username is ok
					dout.writeUTF("UsernameOK");
					dout.flush();
					//get entered password from client
					Enteredpassword=din.readUTF();
					if(Enteredpassword.equals(getPassword(EnteredUsername))){
						System.out.println("Username+Password matched");
						System.out.println("SERVER: Informing successfully login to client...");
						dout.writeUTF("PasswordOK");
						dout.flush();
						//Send the 2nd port to client
						dout.writeUTF("6778");
						dout.flush();
							
						
						//Create a new socket
						ServerSocket ss2=new ServerSocket(Port2);
						while(true) {
						Socket s2=ss2.accept();
						DataInputStream din2=new DataInputStream(s2.getInputStream());
						DataOutputStream dout2=new DataOutputStream(s2.getOutputStream());
						ObjectOutputStream Obj=new ObjectOutputStream(s2.getOutputStream());
						Thread t=new ClientHandler2(s2,EnteredUsername,din2,dout2,Obj);
						t.start();
						}
					}else {
						System.out.println("Username + Password didnt match");
						System.out.println("Inform not successfully login to client...");
						dout.writeUTF("Failed");
						dout.flush();
						s1.close();
					}
				}else {
						System.out.println(EnteredUsername+" not found in list");
						dout.writeUTF("Failed");
						dout.flush();
						s1.close();
					}
		}
		catch (Exception e){ 
            //s.close(); 
            e.printStackTrace();}	
	}
		
	
	//return true if the username in parameter is in list
		static Boolean CheckUsername(String user) throws IOException {
			Boolean result=false;
				File file = new File(DirectoryToUserInfo);
				FileReader filereader = new FileReader(file);
				BufferedReader br1 = new BufferedReader(filereader);
				String line = null;
				while((line = br1.readLine()) != null)
				{
					String lines[] = null;
					lines = line.split("\\s+");
					String username = lines[0];
					//String password = lines[1];
					if(username.equals(user)) {
						result=true;
						break;
					}
		}
				return result;
			}
//This method return the appropriate password of the entered username
		static String getPassword(String Username) throws IOException {
			String Password="";
			String username="";
			File file = new File(DirectoryToUserInfo);
			FileReader filereader = new FileReader(file);
			BufferedReader br1 = new BufferedReader(filereader);
			String line = null;
			while((line = br1.readLine()) != null)
			{
				String lines[] = null;
				lines = line.split("\\s+");
				username = lines[0];
				Password = lines[1];
				if(username.equals(Username)) {
					break;
				}
			}
			System.out.println("Password: "+Password);
			return Password;
		}

}

