package Daria_Mautzhanova;

public class lowGradeException extends Exception {
    public lowGradeException(String name, int grade) {
        super("У " + name + " низкая оценка: " + grade);
    }
}
