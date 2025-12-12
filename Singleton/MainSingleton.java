package Singleton;

public class MainSingleton {
    public static void main(String[] args) {

        ConfiguracionApp c1 = ConfiguracionApp.getInstance();
        ConfiguracionApp c2 = ConfiguracionApp.getInstance();

        c1.setIdioma("ENGLISH");

        System.out.println(c2.getIdioma());
    }
}
