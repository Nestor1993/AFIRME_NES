package NestorGonzalez.NestorGonzalez;

import com.jcraft.jsch.*;

import java.util.Properties;
import java.util.Vector;

public class SFTPConnection {

    private static final String HOST = "10.210.0.212";
    private static final int PORT = 22;
    private static final String USER = "ec2-user";
    private static final String PRIVATE_KEY_PATH = "C:/Users/nesto/Documents/PROJECTS/BANORTE/aws-banorte 1/banorte_openssh.key"; // clave en formato OpenSSH
    private static final String PRIVATE_KEY_PASSPHRASE = "admin@123"; // pon la passphrase si tiene, o null

    public static Session connect() {
    	
        Session session = null;

        try {
            JSch jsch = new JSch();

            if (PRIVATE_KEY_PASSPHRASE != null) {
                jsch.addIdentity(PRIVATE_KEY_PATH, PRIVATE_KEY_PASSPHRASE);
            } else {
                jsch.addIdentity(PRIVATE_KEY_PATH);
            }

            session = jsch.getSession(USER, HOST, PORT);
            
            session.setConfig("LogLevel", "DEBUG");

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);

            session.connect();
            System.out.println("✅ Conexión SFTP establecida.");
        } catch (JSchException e) {
            System.err.println("❌ Error al conectar: " + e.getMessage());
        }

        return session;
    }

    public static void listFiles(Session session, String remoteDirPath) {
        ChannelSftp sftp = null;
        Channel channel = null;

        try {
            channel = session.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;

            sftp.cd(remoteDirPath); // Cambiar a directorio remoto
            Vector<ChannelSftp.LsEntry> files = sftp.ls(remoteDirPath); // Listar archivos

            System.out.println("📁 Archivos en " + remoteDirPath + ":");
            for (ChannelSftp.LsEntry entry : files) {
                System.out.println(entry.getFilename()); // Mostrar nombre de cada archivo
            }
        } catch (Exception e) {
            System.err.println("❌ Error al listar archivos: " + e.getMessage());
        } finally {
            if (sftp != null) sftp.disconnect();
            if (channel != null) channel.disconnect();
        }
    }

    public static void uploadFile(Session session, String localFilePath, String remoteDirPath) {
        ChannelSftp sftp = null;
        Channel channel = null;

        try {
            channel = session.openChannel("sftp");
            channel.connect();
            sftp = (ChannelSftp) channel;

            sftp.cd(remoteDirPath); // Cambiar a directorio remoto
            sftp.put(localFilePath, ".", ChannelSftp.OVERWRITE); // Subir el archivo

            System.out.println("📤 Archivo subido correctamente: " + localFilePath);
        } catch (Exception e) {
            System.err.println("❌ Error al subir archivo: " + e.getMessage());
        } finally {
            if (sftp != null) sftp.disconnect();
            if (channel != null) channel.disconnect();
        }
    }

    public static void disconnect(Session session) {
        if (session != null && session.isConnected()) {
            session.disconnect();
            System.out.println("🔌 Sesión SFTP cerrada.");
        }
    }

    public static void main(String[] args) {
        Session session = connect();

        if (session != null && session.isConnected()) {
            // Ruta local y remota (ajusta según tus archivos)
            String localPath = "C:/Users/nesto/Downloads/MERGED_CODE_ONE_LEG.txt";
            String remotePath = "/home/oracle/Oracle/Middleware/Oracle_Home/user_projects/domains/VPH_messages/Inputs/CBLDeals";

            // Listar archivos en el directorio remoto antes de subir el archivo
            listFiles(session, remotePath);

            // Subir archivo
            uploadFile(session, localPath, remotePath);

            disconnect(session);
        }
    }
}
