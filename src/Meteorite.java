import java.io.Serializable;

public class Meteorite implements Serializable{
    
    private String name;
    private String id;
    private String nametype;
    private String recclass;
    private String mass;
    private String fall;
    private String year;
    private String reclat;
    private String reclong;
    private Geolocation geolocation;

    public Meteorite(String name, String id, String nametype, String recclass, String mass, String fall, String year,
            String reclat, String reclong, Geolocation geolocation) {
        this.name = name;
        this.id = id;
        this.nametype = nametype;
        this.recclass = recclass;
        this.mass = mass;
        this.fall = fall;
        this.year = year;
        this.reclat = reclat;
        this.reclong = reclong;
        this.geolocation = geolocation;
    }

    public String display(){
        return "name = " + name + ", id = " + id + ", recclass = " + recclass + ", mass = " + mass + ", year = " + (year != null ? year.substring(0,4) : year);
    }

    @Override
    public String toString() {
        return "Meteorite [name=" + name + ", id=" + id + ", nametype=" + nametype + ", recclass=" + recclass
                + ", mass=" + mass + ", fall=" + fall + ", year=" + (year != null ? year.substring(0,4) : year) + ", reclat=" + reclat + ", reclong=" + reclong
                + ", geolocation=" + geolocation + "]";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getID() {
       return id;
    }
    
    public void setID(String id) {
        this.id = id;
    }
    
    public String getNameType() {
        return nametype;
    }
    
    public void setNameType(String nametype) {
        this.nametype = nametype;
    }
    
    public String getRecclass() {
        return recclass;
    }
    
    public void setRecclass(String recclass) {
        this.recclass = recclass;
    }
    
    public String getMass() {
        return mass;
    }
    
    public void setMass(String mass) {
        this.mass = mass;
    }
    
    public String getFall() {
        return fall;
    }
    
    public void setFall(String fall) {
        this.fall = fall;
    }
    
    public String getYear() {
        return year;
    }
    
    public void setYear(String year) {
        this.year = year;
    }
    
    public String getReclat() {
        return reclat;
    }
    
    public void setReclat(String reclat) {
        this.reclat = reclat;
    }
    
    public String getReclong() {
        return reclong;
    }
    
    public void setReclong(String reclong) {
        this.reclong = reclong;
    }
    
    public Geolocation getLocation() {
        return geolocation;
    }
    
    public void setLocation(Geolocation geolocation) {
        this.geolocation = geolocation;
    }
}
