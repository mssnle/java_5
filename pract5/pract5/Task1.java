package pract5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task1 {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Athlete("Дмитрий", 95, 180, "тяжёлая атлетика", 48));
        people.add(new Adult("Анна", 55, 165));
        people.add(new Senior("Мария", 58, 160, 70));

        System.out.println("До сортировки:");
        printAll(people);
        Collections.sort(people);
        System.out.println("После сортировки по ИМТ:");
        printAll(people);
    }

    private static void printAll(List<Person> people) {
        for (Person person : people) {
            System.out.printf("%-10s ИМТ %.2f — %s%n",
                    person.getName(), person.getBmi(), person.getCategory());
        }
    }
}
