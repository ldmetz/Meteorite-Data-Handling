import java.io.Serializable;
import java.util.Arrays;

public class Geolocation implements Serializable{
    
    private String type;
    private double[] coordinates;

    public Geolocation(String type, double[] coordinates){
        this.type = type;
        this.coordinates = coordinates;
    }

    @Override
    public String toString() {
        return "Geolocation [type=" + type + ", coordinates=" + Arrays.toString(coordinates) + "]";
    }

    public String getType() {
        return type;
    }

    public double[] getCoordinates() {
        return coordinates;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setCoordinates(double[] coordinates) {
        this.coordinates = coordinates;
    }
}
