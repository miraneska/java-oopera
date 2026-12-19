import java.util.ArrayList;

public class Show {
    String title;
    int duration;
    Director director;
    private final ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>(listOfActors);
    }

    public void printActors() {
        System.out.println("В этом спектакле играют: ");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println ("Такой актер в списке уже есть.");
        } else {
            listOfActors.add(actor);
        }
    }

    public void replaceActor(Actor newActor, String surname) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Такой актер уже играет в этом спектакле.");
            return;
        }
        for (int i = 0; i < listOfActors.size();  i++) {
            if (surname.equals(listOfActors.get(i).surname)) {
                listOfActors.set(i, newActor);
                return;
            }
        }
        System.out.println("Актер по фамилии " + surname + " не играет в этом спектакле.");
    }
}

