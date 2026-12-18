import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor pavlova = new Actor("Анна", "Павлова", Gender.FEMALE, 152);
        Actor mironov = new Actor("Андрей", "Миронов", Gender.MALE, 182);
        Actor magomaev = new Actor("Муслим", "Магомаев", Gender.MALE, 186);

        Director daneliya = new Director("Георгий", "Данелия", Gender.MALE, 19);
        Director eisenstein = new Director("Сергей", "Эйзенштейн", Gender.MALE, 11);

        Person musicAuthor = new Person("Геннадий", "Гладков", Gender.MALE);
        Person choreographer = new Person("Михаил", "Фокин", Gender.MALE);

        Show show = new Show("Музыкант", 81, daneliya, new ArrayList<>());
        Opera opera = new Opera("От заказа до рассвета", 108, daneliya, new ArrayList<>(), musicAuthor,
                "Рок-опера / хоррор-мюзикл в двух действиях", 16);
        Ballet ballet = new Ballet("Алита", 122, eisenstein, new ArrayList<>(), musicAuthor,
                "Фантастический балет в двух актах с прологом и эпилогом", choreographer);

        show.addActor(pavlova);
        show.addActor(mironov);
        show.printActors();

        opera.addActor(mironov);
        opera.addActor(magomaev);
        opera.printActors();

        ballet.addActor(magomaev);
        ballet.addActor(pavlova);
        ballet.printActors();

        ballet.replaceActor(mironov, "Магомаев");
        ballet.printActors();
        ballet.replaceActor(mironov, "Фокин");

        ballet.showLibrettoText();
        opera.showLibrettoText();
    }
}
