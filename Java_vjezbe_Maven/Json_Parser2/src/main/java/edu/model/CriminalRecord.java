package edu.model;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;
public class CriminalRecord {
    @BsonId
    private ObjectId id;
    private String recordID;
    private String name;
    private String crime;
    private int sentenceYears;
    private String gender;
    private String nationality;
    private String bailStatus;
    private String jailTerm;

    public CriminalRecord (){}
    public CriminalRecord(String name, String crime,int sentenceYears,String gender, String nationality,String bailStatus, String jailTerm){

        this.recordID=recordID;
        this.name=name;
        this.crime=crime;
        this.sentenceYears=sentenceYears;
        this.gender=gender;
        this.nationality=nationality;
        this.bailStatus=bailStatus;
        this.jailTerm=jailTerm;

    }
    public String getRecordID() {return recordID;}
    public void setRecordID(String recordID) {this.recordID = recordID;}
    public ObjectId getId() {return id;}
    public void setId(ObjectId id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getCrime() {return crime;}
    public void setCrime(String crime){this.crime=crime;}
    public int getSentenceYears() {return sentenceYears;}
    public void setSentenceYears(int sentenceYears) {this.sentenceYears=sentenceYears;}
    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender=gender;}
    public String getNationality() {return nationality;}
    public void setNationality(String nationality) {this.nationality=nationality;}
    public String getBailStatus() {return bailStatus;}
    public void setBailStatus(String bailStatus) {this.bailStatus=bailStatus;}
    public String getJailTerm() {return jailTerm;}
    public void setJailTerm(String jailTerm) {this.jailTerm=jailTerm;}

    @Override
    public String toString() {
   return "User{ id "+ id + " Record id= "+ recordID + ", name'"+ name + ", crime'"+ crime +", 'sentenceYears='" + sentenceYears +
           ",gender=" + gender + ",natonality=" + nationality + ", bailStatus=" + bailStatus + ", jailTerm='"+jailTerm+"'}";
}
}
