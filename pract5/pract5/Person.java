package pract5;

import java.util.Objects;

public abstract class Person implements Comparable<Person> {

    private static final double MAX_WEIGHT = 250.0;
    private static final double MAX_HEIGHT = 250.0;

    private final String name;
    private final double weightKg;
    private final double heightCm;

    protected Person(String name, double weightKg, double heightCm) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (weightKg <= 0 || weightKg > MAX_WEIGHT) {
            throw new IllegalArgumentException("Вес должен быть в диапазоне (0; 250] кг: " + weightKg);
        }
        if (heightCm <= 0 || heightCm > MAX_HEIGHT) {
            throw new IllegalArgumentException("Рост должен быть в диапазоне (0; 250] см: " + heightCm);
        }
        this.name = name;
        this.weightKg = weightKg;
        this.heightCm = heightCm;
    }

    public String getName() {
        return name;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getHeightCm() {
        return heightCm;
    }

    public double getBmi() {
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(getBmi(), other.getBmi());
    }
    public String getCategory() {
        double bmi = getBmi();
        if (bmi < 18.5) {
            return "недостаточный вес";
        } else if (bmi < 25.0) {
            return "нормальный вес";
        } else {
            return "избыточный вес";
        }
    }

    @Override
    public String toString() {
        return String.format("%s{name='%s', weight=%.1f, height=%.1f, bmi=%.2f}",
                getClass().getSimpleName(), name, weightKg, heightCm, getBmi());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Person other = (Person) o;
        return Double.compare(weightKg, other.weightKg) == 0
                && Double.compare(heightCm, other.heightCm) == 0
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weightKg, heightCm);
    }
}

class Adult extends Person {
    public Adult(String name, double weightKg, double heightCm) {
        super(name, weightKg, heightCm);
    }
}

class Athlete extends Person {

    private static final double HIGH_MUSCLE_PERCENT = 40.0;

    private final String sport;
    private final double musclePercent;

    public Athlete(String name, double weightKg, double heightCm, String sport, double musclePercent) {
        super(name, weightKg, heightCm);
        if (sport == null || sport.isBlank()) {
            throw new IllegalArgumentException("Вид спорта не может быть пустым");
        }
        if (musclePercent <= 0 || musclePercent >= 100) {
            throw new IllegalArgumentException("Процент мышц должен быть в диапазоне (0; 100): " + musclePercent);
        }
        this.sport = sport;
        this.musclePercent = musclePercent;
    }

    public String getSport() {
        return sport;
    }

    public double getMusclePercent() {
        return musclePercent;
    }

    @Override
    public String getCategory() {
        if (getBmi() >= 25.0 && musclePercent >= HIGH_MUSCLE_PERCENT) {
            return "нормальный вес (высокий ИМТ за счёт мышц)";
        }
        return super.getCategory();
    }

    @Override
    public String toString() {
        return super.toString() + " sport='" + sport + "', muscle=" + musclePercent + "%";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Athlete other = (Athlete) o;
        return Double.compare(musclePercent, other.musclePercent) == 0 && sport.equals(other.sport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sport, musclePercent);
    }
}

class Senior extends Person {

    private static final int MIN_AGE = 65;

    private final int age;

    public Senior(String name, double weightKg, double heightCm, int age) {
        super(name, weightKg, heightCm);
        if (age < MIN_AGE || age > 120) {
            throw new IllegalArgumentException("Возраст должен быть от 65 до 120 лет: " + age);
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String getCategory() {
        double bmi = getBmi();
        if (bmi < 22.0) {
            return "недостаточный вес";
        } else if (bmi < 27.0) {
            return "нормальный вес";
        } else {
            return "избыточный вес";
        }
    }

    @Override
    public String toString() {
        return super.toString() + " age=" + age;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        return age == ((Senior) o).age;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), age);
    }
}

