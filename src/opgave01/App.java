package opgave01;

public class App {
    public static void main(String[] args) {
        Chili[] chilier = {
                new Chili("Jalapeno", 50000),
                new Chili("Habanero", 40000),
                new Chili("Carolina Reaper", 1000000)
        };

        double gennemsnit = avg(chilier);
        Measurable topscorer = max(chilier);

        System.out.println("Gennemsnitlig styrke: " + gennemsnit + " Scoville");

        if (topscorer != null) {
            Chili denStærkeste = (Chili) topscorer;
            System.out.println("Den stærkeste chili er: " + denStærkeste.getNavn() + " med " + denStærkeste.getMeasure() + " Scoville");
        }

    }

    public static Measurable max(Measurable[] objects) {
        if (objects.length == 0) return null;
        Measurable maxObj = objects[0];
        for (Measurable obj : objects) {
            if (obj.getMeasure() > maxObj.getMeasure()) {
                maxObj = obj;
            }
        }
        return maxObj;
    }

    public static double avg(Measurable[] objects) {
        if (objects.length == 0) return 0;
        double sum = 0;
        for (Measurable obj : objects) {
            sum += obj.getMeasure();
        }
        return sum / objects.length;
    }
}
