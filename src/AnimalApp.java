import java.util.ArrayList;
import java.util.List;

public class AnimalApp {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();

        animals.add(new Animal(1, 50.0));
        animals.add(new Monkey(1,25.0,"Banana"));
        animals.add(new Donkey(1,40.0, "Donny"));

        Zoo zoo = new Zoo("New York", animals);

        zoo.printAnimals();
        zoo.feedAnimals();

        List<Animal> filteredAnimals = AnimalsFilter.filterByAge(animals, 10);

        Zoo filteredZoo = new Zoo("City of grown-up animals", filteredAnimals);
        filteredZoo.feedAnimals();

        List<Zoo> zoos = new ArrayList<>();
        zoos.add(zoo);
        zoos.add(filteredZoo);

        System.out.println("\nPractice with lambda:");

        zoos.stream().filter(z -> z.getCity().contains("grown-up")).forEach(Zoo::printAnimals);

    }
}