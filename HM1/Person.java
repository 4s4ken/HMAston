package HM1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public final class Person {
    private final String name;
    private final Date birthDate;

    public Person(String name, Date birthDate) {
        this.name = name;
        this.birthDate = new Date(birthDate.getTime());
    }

    public String getName() {
        return name;
    }

    public Date getBirthDate() {
        return new Date(birthDate.getTime());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person person = (Person) obj;
        return Objects.equals(name, person.name)
                && birthDate.equals(person.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, birthDate);
    }

    @Override
    public String toString() {
        return String.format("Name: %s, date of birth: %s", name, birthDate);
    }

    public static void main(String[] args) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy");
        format.setLenient(false);
        Date date = format.parse("01.01.2004");
        Person person = new Person("Gleb", date);

        date.setTime(0);
        System.out.println("Birth date after changing the original Date: " + format.format(person.getBirthDate()));

        person.getBirthDate().setTime(0);
        System.out.println("Birth date after changing the Date returned by the getter: "
                + format.format(person.getBirthDate()));

        Person same = new Person("Gleb", format.parse("01.01.2004"));
        System.out.println("Equal with same name and birth date? " + person.equals(same));
        System.out.println("Equal with hash code with the same birth date? "
                + (person.hashCode() == same.hashCode()));

        Person other = new Person("Gleb", format.parse("02.02.2004"));
        System.out.println("Equal with different birth date? " + person.equals(other));
        System.out.println("Equal with hash code with a different birth date? "
                + (person.hashCode() == other.hashCode()));
        System.out.println(person);
    }
}
