package utils;
import io.github.cdimascio.dotenv.Dotenv;

public class Configs {
    private static final Dotenv dotenv = Dotenv.load();

    public static final String BASE_URL = dotenv.get("BASE_URL");

    public static final String DEFAULT_USERNAME = dotenv.get("DEFAULT_USERNAME");

    public static final String DEFAULT_PASSWORD = dotenv.get("DEFAULT_PASSWORD");
}
