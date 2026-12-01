package service;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.Base64.Decoder;

public class SavePwd {
    public SavePwd(){

    }

    /**
     * Méthode privée qui effectue la "manipulation de bits" par
     * une opération XOR.
     *
     * @param pwd le message à encrypter/décrypter (tableau d'octets)
     * @param masterPwd le mot de passe qui permet l'encryptage/décryptage (tableau d'octets)
     * @return un tableau d'octets avec l'expression encryptée/décryptée
     */
    private byte[] xorProcess( byte[] pwd, byte[] masterPwd ) {
    byte[] resultat = new byte[pwd.length];
    for (int i = 0; i < pwd.length; i++) {
        resultat[i] += (pwd[i] ^ masterPwd[i % masterPwd.length]);
    }
    return resultat;
    }

    /**
     * Encryptage par "manipulation de bits" (XOR).
     *
     * @param pwd le message à encrypter
     * @param masterPwd le mot de passe pour l'encryptage
     * @return le message encrypté
     */
    public String encrypter( String pwd, String masterPwd ) {
    byte[] pwdBytes = pwd.getBytes();
    byte[] masterPwdBytes = masterPwd.getBytes();
    byte[] resultat = xorProcess(pwdBytes, masterPwdBytes);
    java.util.Base64.Encoder encodeur = Base64.getEncoder();
    return encodeur.encodeToString(resultat);
    }
    /**
     * Décryptage par "manipulation de bits" (XOR).
     *
     * @param pwd le message à décrypter
     * @param masterPwd le mot de mot pour le décryptage
     * @return l'expression décryptée
     */
    public String decrypter( String pwd, String masterPwd ) {
    Decoder decodeur = Base64.getDecoder();
    byte[] masterPwdBytes = masterPwd.getBytes(); 
    byte[] pwdBytes = decodeur.decode(pwd); // decodé
    byte[] resultat = xorProcess(pwdBytes, masterPwdBytes); // chemin inverse avec la clé
    String toReturn = new String(resultat); 
    return toReturn;
    }
    
    // écrire dans le fichier (append)
    public boolean savePwdTo(String domain, String username, String pwd, String fileName){
        boolean success = false;
        String line = domain + ";" + username + ";" + pwd;
        
        try {
            Path filePath
            = Paths.get("src/datas/" + fileName);
            
            // Verify file content
            String content = Files.readString(filePath);

            if (content != ""){
                line = System.getProperty("line.separator") + line;
            }
            
            Files.writeString(filePath, line, StandardOpenOption.APPEND);
            

            System.out.println(content);
        } catch (IOException e) {
            System.out.println("An error occured on pwd export (check file name and path)");
        }    
        return success;
    }

    // create a new .txt file pour pouvoir stocker des passwords de manières pratique
        // Function To Make New File
    public void createNewFile()
    {
        String strName;

        try {

            // Creating BufferedReadered object
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Enter the file name : ");

            // Reading File name
            strName = br.readLine();

            // Reading File Path
            String strPath = "src/datas/";

            // Creating File Object
            File file1 = new File(strPath + "/" + strName + ".txt");

            // Method createNewFile() method creates blank file.
            file1.createNewFile();
        }

        catch (Exception ex1) {
            System.out.print("Failed to create a file.");
        }
    }
}
