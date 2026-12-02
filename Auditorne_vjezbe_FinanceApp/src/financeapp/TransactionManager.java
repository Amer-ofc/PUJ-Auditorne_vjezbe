package financeapp;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCursor;
import java.util.ArrayList;
import org.bson.Document;


public class TransactionManager {
    private final MongoCollection<Document> collection;
    public TransactionManager() {
        MongoDatabase db = MongoDBConnetcion.getDatabase();
        collection = db.getCollection("transactions");
    }
    // snimi transakciju u bazi podataka
    public void addTransaction(Transaction t) {
        collection.insertOne(t.toDocument());
    }
    // Vrati popis transakcija pohranjenih u bazi podataka
    public ArrayList<Transaction> getAllTransactions() {
        ArrayList<Transaction> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();
        while (cursor.hasNext()) {
            Document d = cursor.next();
            list.add(new Transaction(
                    d.getString("Vrsta"),
                    d.getDouble("Iznos"),
                    d.getString("Opis")
            ));
        }
        return list;
    }
    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Prihod")) {
                total += t.getAmount();
            }
        }
        return total;
    }
    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Rashod")) {
                total += t.getAmount();
            }
        }
        return total;
    }

}
