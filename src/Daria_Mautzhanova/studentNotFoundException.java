package Daria_Mautzhanova;

public class studentNotFoundException extends Exception {
    public studentNotFoundException(String name) {
        super("Студент " + name + " не найден!");
    }
}
