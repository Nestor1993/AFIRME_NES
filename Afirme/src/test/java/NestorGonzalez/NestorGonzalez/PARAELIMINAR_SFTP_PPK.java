package NestorGonzalez.NestorGonzalez;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Vector;

public class PARAELIMINAR_SFTP_PPK {
	public static String host = "10.210.0.212";

	public static String user = "ec2-user";

	public static String password = "";

	public static String sourceLocation = "C:/Users/nesto/Downloads/MERGED_CODE_ONE_LEG.txt";

	public static String destinationLocation = "/home/oracle/Oracle/Middleware/Oracle_Home/user_projects/domains/VPH_messages/Inputs/CBLDeals";

	public static String ppkfilepath = "C:/Users/nesto/Documents/PROJECTS/BANORTE/aws-banorte 1/Banorte-new.ppk";

	public static String getFileList(String host1, String user1, String password1, String sourceLocation1,
			String ppkfile) {
		List<String> fileList = new ArrayList<>();
		String filenamelist = "";
		host = host1;
		user = user1;
		password = password1;
		sourceLocation = sourceLocation1;
		ppkfilepath = ppkfile;
		System.out.println("file path " + ppkfilepath);
		try {
			Properties config = new Properties();
			System.out.println("lien 41 ");
			config.put("StrictHostKeyChecking", "no");
			System.out.println("lien 44 ");
			JSch jsch = new JSch();
			System.out.println("lien 46 " + jsch);
			Session session = jsch.getSession(user, host, 22);
			System.out.println("session " + session);
			jsch.addIdentity(ppkfilepath, password);
			System.out.println("Came");
			session.setConfig(config);
			session.connect();
			ChannelSftp channel = (ChannelSftp) session.openChannel("sftp");
			channel.connect();
			Vector<ChannelSftp.LsEntry> fileListEntries = channel.ls(sourceLocation);
			for (ChannelSftp.LsEntry entry : fileListEntries) {
				if (!entry.getAttrs().isDir())
					fileList.add(entry.getFilename());
			}
			channel.exit();
			session.disconnect();
			for (String fileName : fileList)
				filenamelist = filenamelist + fileName + ",";
		} catch (Throwable e) {
			e.printStackTrace();
			filenamelist = e.toString();
		}
		System.out.println("76");
		return filenamelist;
	}

	public static void fileUpload(String host1, String user1, String password1, String sourceLocation1,
			String destinationLocation1, String ppkfile) {
		System.out.println("*************************PROGRAM GETTING STARTED***********************");
		System.out.println("SFTP Server connectivity property declaration getting STARTED");
		host = host1;
		user = user1;
		password = password1;
		sourceLocation = sourceLocation1;
		destinationLocation = destinationLocation1;
		ppkfilepath = ppkfile;
		System.out.println("SFTP Server connectivity property declaration getting ENDED");
		try {
			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");
			JSch jsch = new JSch();
			Session session = jsch.getSession(user, host, 22);
			//jsch.addIdentity(ppkfilepath, password);
			System.out.println("SFTP session created successfully");
			session.setConfig(config);
			session.connect();
			System.out.println("SFTP connectivity created successfully");
			ChannelSftp channel = (ChannelSftp) session.openChannel("sftp");
			channel.connect();
			System.out.println("SFTP Channel connectivity created successfully");
			System.out.println("File upload started");
			channel.put(sourceLocation, destinationLocation);
			System.out.println("File upload done");
			channel.exit();
			System.out.println("SFTP Channel exited");
			session.disconnect();
			System.out.println("SFTP Server Disconnected");
			System.out.println("PLEASE CONNECT WITH SERVER AND CHECK THE FILE");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void filetoFetch(String host1, String user1, String password1, String sourceLocation1,
			String destinationLocation1, String ppkfile) {
		System.out.println("*************************PROGRAM GETTING STARTED***********************");
		System.out.println("SFTP Server connectivity property declaration getting STARTED");
		host = host1;
		user = user1;
		password = password1;
		sourceLocation = sourceLocation1;
		destinationLocation = destinationLocation1;
		ppkfilepath = ppkfile;
		System.out.println("SFTP Server connectivity property declaration getting ENDED");
		try {
			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");
			JSch jsch = new JSch();
			Session session = jsch.getSession(user, host, 22);
			jsch.addIdentity(ppkfilepath, password);
			System.out.println("SFTP session created successfully");
			session.setConfig(config);
			session.connect();
			System.out.println("SFTP connectivity created successfully");
			ChannelSftp channel = (ChannelSftp) session.openChannel("sftp");
			channel.connect();
			System.out.println("SFTP Channel connectivity created successfully");
			System.out.println("File fetch started");
			try {
				channel.get(sourceLocation, destinationLocation);
			} catch (SftpException e) {
				System.err.println("Error fetching remote file: " + e.getMessage());
				e.printStackTrace();
			}
			System.out.println("File fetch done in " + destinationLocation);
			channel.exit();
			System.out.println("SFTP Channel exited");
			session.disconnect();
			System.out.println("SFTP Server Disconnected");
			System.out.println("PLEASE CONNECT WITH SERVER AND CHECK THE FILE");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		fileUpload("10.210.0.212", "ec2-user", "volante123", "C:/Users/nesto/Downloads/MERGED_CODE_ONE_LEG.txt",
				"/home/oracle/Oracle/Middleware/Oracle_Home/user_projects/domains/VPH_messages/Inputs/CBLDeals",
				"C:/Users/nesto/Documents/PROJECTS/BANORTE/aws-banorte 1/Banorte-new.ppk");
		// String s =
		// getFileList("s-4dd5e041a19b4ec8a.server.transfer.eu-central-1.amazonaws.com",
		// "pay-trans-sit-ftp-volante-user", "1E8tboLN",
		// "/Sweden/Outbound/Post-conversion/Handelsbanken/Pain001/",
		// "G:\\DATA\\Automation\\IKANO\\Pomissue\\New_folder\\ikano_dk-master\\Cartridge\\ppk\\SFTP_IKANO_SIT.ppk");
		// System.out.println(s);
	}
}
