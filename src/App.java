import service.*;

public class App {
    public static void main(String[] args) throws Exception {
        String masterPwd = "Soleil123";
        SavePwd savePwd = new SavePwd();
        PasswordCreator pc = new PasswordCreator();

        String pwd = pc.generateAdvancedPassword(5, 4, '-');
        System.out.println(pwd);
        pwd = savePwd.encrypter(pwd, masterPwd);
        System.out.println(pwd);
        savePwd.createNewFile();
        savePwd.savePwdTo("EMF", "BurgbacherK", pwd, "pwd1.txt");
    }
}
