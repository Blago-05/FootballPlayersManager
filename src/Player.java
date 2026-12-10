
public class Player {

    private int id;
    private String firstName;
    private String lastName;
    private String team;
    private String position;
    private String nationality;
    private int age;
    private int shirtNumber;

    // Конструктор
    public Player(int id, String firstName, String lastName,
                  String team, String position,
                  String nationality, int age, int shirtNumber) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.team = team;
        this.position = position;
        this.nationality = nationality;
        this.age = age;
        this.shirtNumber = shirtNumber;
    }

    // Методи за извличане на данните

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getTeam() {
        return team;
    }

    public String getPosition() {
        return position;
    }

    public String getNationality() {
        return nationality;
    }

    public int getAge() {
        return age;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }
}

   
