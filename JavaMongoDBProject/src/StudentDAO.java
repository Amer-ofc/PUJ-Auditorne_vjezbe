import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

public class StudentDAO {
private MongoCollection<Document> kolekcija;

public StudentDAO(MongoDatabase database) {
    kolekcija= database.getCollection("Studenti");
}

//CREATE
    public void dodajStudenta(String ime,String prezime,int godinaStudija,String smjer){

    Document student = new Document("ime",ime)
            .append("prezime",prezime)
            .append("godinaStudija",godinaStudija)
            .append("smjer",smjer)
            .append("aktivan",true);
    kolekcija.insertOne(student);

        System.out.println("Student je uspjesno dodan!");
        System.out.println("ID Studenta:"+student.getObjectId("_id"));

    }
    //READ - svi studenti
    public void prikaziSveStudente(){
    for(Document student : kolekcija.find()){
        System.out.println(student.toJson());
    }
    }

    //READ - student prema ObjectId vrijednosti
    public void prikaziStudenta(String id){
    ObjectId objectId = new ObjectId(id);

    Document student = kolekcija.find(Filters.eq("_id",objectId)).first();
    if(student!=null){
        System.out.println(student.toJson());
    }else{
        System.out.println("Student nije pronadjen!");
    }
    }

    //UPDATE
    public void azurirajStudenta(String id,String novoIme,String novoPrezime,int novaGodina){
    ObjectId objectId = new ObjectId(id);
    var rezultat = kolekcija.updateOne(Filters.eq("_id",objectId),Updates.combine(
            Updates.set("ime",novoIme),
            Updates.set("prezime",novoPrezime),
            Updates.set("godinaStudija",novaGodina)
    ));

    if(rezultat.getMatchedCount()>0){
        System.out.println("Student uspjesno azuriran");
    }else{
        System.out.println("Student nije pronadjen!");
    }


    }

    //DELETE
    public void obrisiStudenta(String id){
    ObjectId objectId = new ObjectId(id);
    var rezultat = kolekcija.deleteOne(Filters.eq("_id",objectId));
    if(rezultat.getDeletedCount()>0){
        System.out.println("Student uspjesno obrisan");
    }else{
        System.out.println("Student nije pronadjen!");
    }
    }
}
