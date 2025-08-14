import java.util.Locale;

public class HoraDoSistema {
    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        String idioma = locale.getDisplayLanguage();
        String pais = locale.getDisplayCountry();
        System.out.println("Idioma do sistema: " + idioma + " (" + locale.toLanguageTag() + ")");
        System.out.println("País: " + pais);
    }
}
