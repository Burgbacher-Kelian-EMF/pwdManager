package service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class PasswordCreator {
    // characters in pwd
    ArrayList<Character> characters = new ArrayList<>(Arrays.asList('A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/', '@', '*', '#', '%', '&', '='));


    public PasswordCreator(){

    }

    // genereate a simple password
    public String generateSimplePassword(int length){
        Random random = new Random();
        String pwd = "";
        for (int i = 0; i < length; i++) {
            pwd += characters.get(random.nextInt(characters.size()));
        }
        return pwd;
    }
    public String generateAdvancedPassword(int nbCharPerBlock, int nbBlock, char separator){
                Random random = new Random();
        String pwd = "";
        for (int index = 0; index < nbBlock; index++) {
            for (int i = 0; i < nbCharPerBlock; i++) {
                pwd += characters.get(random.nextInt(characters.size()));
            }
            if (index != nbBlock-1){
                pwd += separator;
            }
        }
        return pwd;
    }
}
