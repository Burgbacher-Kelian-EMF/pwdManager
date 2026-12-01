package service;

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
    public boolean savePwdTo(String path, String username, String pwd){
        boolean success = false;
        
        return success;
    }
}
