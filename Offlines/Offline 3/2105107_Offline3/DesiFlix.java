import java.util.*;

interface Observer{
    void Update(String movieName, String genre);
}

class User implements Observer {
    private final String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void Update(String movieName, String genre) {
        new Thread() {
            @Override
            public void run() {
                System.out.println("Notification to " + name + ": New " + genre + " movie uploaded - " + movieName);
            }
        }.start();
        
    }
}

interface Subject{
    void attach(String genre,Observer ob);
    void detach(String genre,Observer ob);
    void notifyAll(String genre, String movie);
}

class GenreNotifier implements Subject {
    private final Map<String, List<Observer>> genreObservers = new HashMap<>();

    public GenreNotifier() {
        genreObservers.put("Thriller", new ArrayList<>());
        genreObservers.put("Horror", new ArrayList<>());
        genreObservers.put("Comedy", new ArrayList<>());
    }

    @Override
    public synchronized void attach(String genre, Observer ob) {
        List<Observer> observers = genreObservers.get(genre);
        if (observers != null) {
            observers.add(ob);
        }
    }

    @Override
    public void detach(String genre, Observer ob) {
        List<Observer> observers = genreObservers.get(genre);
        if (observers != null) {
            observers.remove(ob);
        }
    }

    @Override
    public void notifyAll(String genre, String movieName) {
        List<Observer> observers = genreObservers.get(genre);
        if (observers != null) {
            for (Observer ob : observers) {
                ob.Update(movieName, genre); // Send notifications asynchronously
            }
        }
    }
}



class Admin{
    private static final Scanner scanner = new Scanner(System.in);


    public  void addUser(Map<String, User> users) {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        if (users.containsKey(name)) {
            System.out.println("User already exists!");
        } else {
            users.put(name, new User(name));
            System.out.println("User " + name + " added.");
        }
    }

    public  void removeUser(Map<String, User> users, GenreNotifier notifier) {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        User user = users.remove(name);
        if (user != null) {
            notifier.detach("Thriller", user);
            notifier.detach("Horror", user);
            notifier.detach("Comedy", user);
            System.out.println("User " + name + " removed.");
        } else {
            System.out.println("User not found!");
        }
    }

    public void addGenreSubscription(Map<String, User> users, GenreNotifier notifier) {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        User user = users.get(name);
        if (user != null) {
            System.out.print("Enter genre (Thriller/Horror/Comedy) name: ");
            String genreName = scanner.nextLine();
            notifier.attach(genreName, user);
            System.out.println("User " + name + " subscribed to " + genreName + ".");
        } else {
            System.out.println("User not found!");
        }
    }

    public void removeGenreSubscription(Map<String, User> users, GenreNotifier notifier) {
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        User user = users.get(name);
        if (user != null) {
            System.out.print("Enter genre (Thriller/Horror/Comedy) name: ");
            String genreName = scanner.nextLine();
            notifier.detach(genreName, user);
            System.out.println("User " + name + " unsubscribed from " + genreName + ".");
        } else {
            System.out.println("User not found!");
        }
    }

    public void uploadMovie(GenreNotifier notifier) {
        System.out.print("Enter genre (Thriller/Horror/Comedy) name: ");
        String genre = scanner.nextLine();
        System.out.print("Enter movie name: ");
        String movieName = scanner.nextLine();
        notifier.notifyAll(genre, movieName);
        System.out.println("Movie " + movieName + " uploaded to " + genre + ".");
    }

}


public class DesiFlix {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        GenreNotifier notifier = new GenreNotifier();
        Map<String, User> users = new HashMap<>();
        Admin admin = new Admin();

        while (true) {
            System.out.println("\n--- DesiFlix Menu ---");
            System.out.println("1. Add User");
            System.out.println("2. Remove User");
            System.out.println("3. Add Genre Subscription");
            System.out.println("4. Remove Genre Subscription");
            System.out.println("5. Upload Movie");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> admin.addUser(users);
                case 2 -> admin.removeUser(users, notifier);
                case 3 -> admin.addGenreSubscription(users, notifier);
                case 4 -> admin.removeGenreSubscription(users, notifier);
                case 5 -> admin.uploadMovie(notifier);
                case 6 -> {
                    // notifier.shutdownNotifier();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }

    }

}
