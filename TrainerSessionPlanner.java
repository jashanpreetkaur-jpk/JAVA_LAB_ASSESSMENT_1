package DAY_13;

class Trainer {

    void sessionDetails(String trainerName) {

        System.out.println("Trainer Name : " + trainerName);
    }

    void sessionDetails(String trainerName, String subject) {

        System.out.println("Trainer Name : " + trainerName);
        System.out.println("Subject      : " + subject);
    }

    void sessionDetails(String trainerName, String subject, int duration) {

        System.out.println("Trainer Name : " + trainerName);
        System.out.println("Subject      : " + subject);
        System.out.println("Duration     : " + duration + " Hours");
    }
}

public class TrainerSessionPlanner {

    public static void main(String[] args) {

        Trainer t = new Trainer();

        System.out.println("===== TRAINER SESSION =====");

        t.sessionDetails("Rahul");

        System.out.println();

        t.sessionDetails("Rahul", "Java");

        System.out.println();

        t.sessionDetails("Rahul", "Java", 3);

    }
}