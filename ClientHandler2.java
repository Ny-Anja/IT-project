package myFTP;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler2 extends Thread{
	static String UserContentDirectories="C:\\Users\\Anja\\Desktop\\FTPserverfiles\\directories.txt";//File2
	Socket s2;
	String EnteredUsername;
	DataInputStream din2;
	DataOutputStream dout2;
	ObjectOutputStream Obj;
	public ClientHandler2(Socket s2,String EnteredUsername,DataInputStream din2,DataOutputStream dout2,ObjectOutputStream Obj) {
		this.s2=s2;
		this.din2=din2;
		this.dout2=dout2;
		this.Obj=Obj;
		this.EnteredUsername=EnteredUsername;
	}
	
	public void run() {
		String Command;
		System.out.println("Connected to"+s2.getInetAddress());
		
		//
		try {
		String Dir=getUserDirectory(EnteredUsername);
		
		dout2.writeUTF("Enter your command: (Show my directories/Close)");
		dout2.flush();
		while(true) {
		Command=din2.readUTF();
		System.out.println("CLIENT: "+Command);
		
		if (Command.equals ("Show my directories")||Command.equals("Close")) {
			System.out.println("CLIENT: "+Command);
			System.out.println("Directories for "+EnteredUsername);
			String dirs[]=PrintDirs (EnteredUsername);
			Obj.writeObject(dirs);
			Obj.flush();
			}
		else {
			Dir=Dir+"\\"+Command;
			File WantedFile=new File(Dir);
			
			if(WantedFile.isDirectory()) {
				Obj.writeObject(GetFilesInDirectory(Dir));
				Obj.flush();
			}
			else {
				sendFile(Dir, s2);
				s2.close();
				
			}
		
		} 
		}
	}catch (IOException e) { 
        e.printStackTrace();}
		}
	
	
	static String getUserDirectory(String username) throws IOException {
		String directory="";
		File file = new File(UserContentDirectories);
		FileReader filereader = new FileReader(file);
		BufferedReader br = new BufferedReader(filereader);
		String line = null;
		while((line = br.readLine()) != null)
		{
			String lines[] = null;
			lines = line.split("\\s+");
			directory=lines[1];
			if(username.equals(lines[0])) {
				break;
			}
		}
		br.close();
	
	return directory;
}
	//This method take a directory in parameter and return the filenames in the directory as an array of string 
		static String[] GetFilesInDirectory(String dir) {
			String dirs[];
			File f=new File(dir);
			dirs=f.list();
			return dirs;
		}
	//This method return contents of the User's as an array of string 
		static String[] PrintDirs(String user) throws IOException{
			String userDirs=getUserDirectory(user);
			String contents[];
			System.out.println("getUserdirectories returned "+userDirs);
			File f=new File(userDirs);
			contents=f.list();
			for(int i=0;i<contents.length;i++) {
				System.out.println(contents[i]);
			}
			return contents;	
		}
		//This method send file to the client
		static void sendFile(String FileDirectory, Socket s) throws IOException {
				DataInputStream in=new DataInputStream(s.getInputStream());
				DataOutputStream out=new DataOutputStream(s.getOutputStream());
				FileInputStream fr=new FileInputStream(FileDirectory);
				byte[] b=new byte[200002];
				fr.read(b, 0, b.length);
				System.out.println("Sending file to Client...");
				out.write(b, 0, b.length);
				out.flush();
				System.out.println("File Sent");
			}	
}
