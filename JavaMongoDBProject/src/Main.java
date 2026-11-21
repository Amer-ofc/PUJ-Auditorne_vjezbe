import com.mongodb.client.MongoDatabase;
public class Main {
    public static void main(String args[]) {
        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }
        System.out.println("Aplikacija koristi bazu: " + database.getName());


        StudentDAO studentDAO = new StudentDAO(database);

        //CREATE
        studentDAO.dodajStudenta(
                "Adnan",
                "Mujic",
                2,
                "IT i racunarstvo"
        );

        //READ
        System.out.println("\\n -- SVI STUDENTI ---");
        studentDAO.prikaziSveStudente();

        MongoDBConnection.disconnect();
    }
}
