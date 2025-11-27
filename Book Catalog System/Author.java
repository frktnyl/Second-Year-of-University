public class Author {
    private String name;
    private String surname;
    private int birthYear;

    public Author(String name, String surname, int birthYear) {
        this.name = name;
        this.surname = surname;
        this.birthYear = birthYear;
    }

    public String printAuthorInfos() {
        System.out.println("-- Informations of Author --");
        System.out.println("\nName: " + name + " " + surname + "\nBirth Year: " + birthYear);
        return name + " " + surname + " " + birthYear;
    }
}
