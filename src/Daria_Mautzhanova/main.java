package Daria_Mautzhanova;

import java.util.*;

public class main {

    public static void findGrade(Map<String, Integer> grades, String name)
            throws studentNotFoundException, lowGradeException {

        if (!grades.containsKey(name)) {
            throw new studentNotFoundException(name);
        }

        int grade = grades.get(name);
        if (grade < 50) {
            throw new lowGradeException(name, grade);
        }

        System.out.println(name + " имеет хорошую оценку: " + grade);
    }

    public static void main(String[] args) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Daria", 90);
        grades.put("Erlan", 45);
        grades.put("Ainur", 70);

        String[] names = {"Daria", "Erlan", "Nurlan"};

        for (String n : names) {
            try {
                findGrade(grades, n);
            } catch (studentNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (lowGradeException e) {
                System.out.println("Предупреждение: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Неизвестная ошибка: " + e.getMessage());
            }
        }
    }
}
