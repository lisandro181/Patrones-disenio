package Singleton;

public class ConfiguracionApp {

    private static ConfiguracionApp instance;

    private String idioma;

    private ConfiguracionApp() {
        idioma = "ENGLISH";
    }

    public static ConfiguracionApp getInstance() {
        if (instance == null) {
            instance = new ConfiguracionApp();
        }
        return instance;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}
