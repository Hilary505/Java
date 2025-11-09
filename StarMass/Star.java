import java.util.Objects;
public class Star extends CelestialObject{
      private double magnitude;

      public double getMagnitude(){
        return magnitude;
      }

      public void setMagnitude(double magnitude){
        this.magnitude = magnitude;
      }

      public Star() {
        super("Soleil", 0.0, 0.0, 0.0, 0);
        this.magnitude = 0.0;
      }

      public Star(String name, double x, double y, double z,double magnitude, int mass){
        super(name, x, y, z, mass);
        this.magnitude = magnitude;
      }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Star other = (Star) obj;
        return Double.compare(other.magnitude, magnitude) == 0 &&
               Double.compare(other.getX(), getX()) == 0 &&
               Double.compare(other.getY(), getY()) == 0 &&
               Double.compare(other.getZ(), getZ()) == 0 &&
               Objects.equals(getName(),other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getX(), getY(), getZ(), magnitude);
    }

    @Override
    public String toString() {
        return String.format("%s shines at the %.3f magnitude", getName(), magnitude);
    }
}