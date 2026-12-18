public class Director extends Person {
    int numberOfShows;

    public Director(String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return "Имя: " + name + "\n" + "Фамилия: " + surname + "\n" +
                "Количество поставленных спектаклей: " + numberOfShows;
    }

    public void showDirectorInfo() {
        System.out.println(this);
    }
}
